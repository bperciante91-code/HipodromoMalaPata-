package com.example.ObligatorioHipodromo.presentador;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;


import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

import com.example.ObligatorioHipodromo.dtos.*;
import com.example.ObligatorioHipodromo.modelo.*;
import com.example.ObligatorioHipodromo.observador.Observable;
import com.example.ObligatorioHipodromo.observador.Observador;

@RestController
@RequestMapping("/jugador")
@SessionScope
public class PresentadorTableroJugador implements Observador {
    
    private final Fachada fachada;
    private ConexionNavegador navegador;
    private Jugador jugador;
    
    public PresentadorTableroJugador(Fachada fachada, ConexionNavegador navegador) {
        this.fachada = fachada;
        this.navegador = navegador;
    }
    
    @GetMapping(value = "/conectar", produces = {"text/event-stream"})
    public SseEmitter conectar() {
        navegador.conectarSSE();
        return navegador.getConexionSSE();
    }

    @PostMapping("/iniciar")
    public Commands iniciarTablero(HttpSession session) throws IngresoInvalidoException {
        this.jugador = obtenerJugador(session);
        fachada.agregarObservador(this);
        return armarTablero();
    }

    @PostMapping("/salir")
    public Commands salir() {
        fachada.quitarObservador(this);
        navegador.cerrarConexion();
        return null;
    }
    
    @PostMapping("/apuesta/preparar")
    public Commands prepararApuesta(
            @RequestParam int carreraId,
            @RequestParam int numeroRegistro,
            @RequestParam String nombreModalidad,
            @RequestParam double monto,
            HttpSession session) throws IngresoInvalidoException {

        obtenerJugador(session);
        Carrera carrera = buscarCarreraAbierta(carreraId);
        Registro registro = buscarRegistro(carrera, numeroRegistro);
        Modalidad modalidad = buscarModalidad(nombreModalidad);

        ConfirmacionApuestaDto confirmacion = new ConfirmacionApuestaDto(
            carrera.getNumero(), carrera.getNombre(), registro, modalidad, monto);

        session.setAttribute("pendienteCarreraId", carreraId);
        session.setAttribute("pendienteRegistroNum", numeroRegistro);
        session.setAttribute("pendienteModalidad", nombreModalidad);
        session.setAttribute("pendienteMonto", monto);

        return Commands.create(new Command("confirmacionApuesta", confirmacion));
    }

    @PostMapping("/apuesta/confirmar")
    public Commands confirmarApuesta(@RequestParam String password, HttpSession session) throws IngresoInvalidoException {
        Jugador jugador = obtenerJugador(session);
        if (!jugador.getPassword().equals(password)) throw new IngresoInvalidoException("Contraseña incorrecta");

        Integer carreraId = (Integer) session.getAttribute("pendienteCarreraId");
        if (carreraId == null) throw new IngresoInvalidoException("No hay apuesta en curso");

        Integer registroNum = (Integer) session.getAttribute("pendienteRegistroNum");
        String nombreModalidad = (String) session.getAttribute("pendienteModalidad");
        Double monto = (Double) session.getAttribute("pendienteMonto");

        Carrera carrera = buscarCarreraAbierta(carreraId);
        Registro registro = buscarRegistro(carrera, registroNum);
        Modalidad modalidad = buscarModalidad(nombreModalidad);

        fachada.registrarApuesta(jugador, registro, modalidad, monto, carrera);
        limpiarPendiente(session);

        return armarTablero();
    }

    @PostMapping("/apuesta/descartar")
    public Commands descartarApuesta(HttpSession session) throws IngresoInvalidoException {
        Jugador jugador = obtenerJugador(session);
        limpiarPendiente(session);
        return armarTablero();
    }



    /*armarTablero reúne todo lo que necesita la vista del jugador, 
    lo convierte a DTOs, lo empaqueta en comandos y lo devuelve listo para que 
    el frontend lo procese. Así los tres endpoints que lo llaman (cargarTablero, 
    confirmarApuesta, descartarApuesta) no repiten ese código */

    private Commands armarTablero() {
        JugadorDto datosJugador = new JugadorDto(
            this.jugador.getNombreCompleto(), 
            this.jugador.getSaldo(),
            fachada.getTotalApostadoJugador(this.jugador),
            fachada.getTotalGanadoJugador(this.jugador));

        List<Carrera> carrerasAbiertas = getCarrerasAbiertas();
        Command cmdCarreras = carrerasAbiertas.isEmpty()
        ? new Command("mensajeCarreras", "No hay carreras abiertas")
        : new Command("carrerasDisponibles", CarreraDto.fromList(carrerasAbiertas));

        return Commands.create(
            new Command("datosJugador", datosJugador),
            cmdCarreras,
            new Command("modalidades", ModalidadDto.fromList(fachada.getModalidades())),
            new Command("misApuestas", convertirApuestasADto(fachada.getApuestasDe(jugador))));
    }

    private List<Carrera> getCarrerasAbiertas() {
        List<Carrera> abiertas = new ArrayList<>();
        for (Jornada jornada : fachada.getJornadas()) {
            for (Carrera carrera : jornada.getCarreras()) {
                if (carrera.permiteApuestas()) abiertas.add(carrera);
            }
        }
        return abiertas;
    }

    private Carrera buscarCarreraAbierta(int id) throws IngresoInvalidoException {
        for (Carrera c : getCarrerasAbiertas()) {
            if (c.getId() == id) return c;
        }
        throw new IngresoInvalidoException("Esta carrera ya no recibe apuestas");
    }

    private Registro buscarRegistro(Carrera carrera, int numero) throws IngresoInvalidoException {
        for (Registro r : carrera.getRegistros()) {
            if (r.getNumero() == numero) return r;
        }
        throw new IngresoInvalidoException("Caballo no encontrado");
    }

    private Modalidad buscarModalidad(String nombre) throws IngresoInvalidoException {
        for (Modalidad m : fachada.getModalidades()) {
            if (m.getNombre().equals(nombre)) return m;
        }
        throw new IngresoInvalidoException("Modalidad no encontrada");
    }

    private List<ApuestaDto> convertirApuestasADto(List<Apuesta> apuestas) {
        List<ApuestaDto> dtos = new ArrayList<>();
        for (Apuesta apuesta : apuestas) {
            Carrera carrera = apuesta.getCarrera();
            dtos.add(new ApuestaDto(apuesta, carrera.getNombre(), carrera.getNumero()));
        }
        return dtos;
    }

    private Jugador obtenerJugador(HttpSession session) throws IngresoInvalidoException {
        Jugador jugador = (Jugador) session.getAttribute("jugador");
        if (jugador == null) throw new IngresoInvalidoException("No hay sesión activa");
        return jugador;
    }

    private void limpiarPendiente(HttpSession session) {
        session.removeAttribute("pendienteCarreraId");
        session.removeAttribute("pendienteRegistroNum");
        session.removeAttribute("pendienteModalidad");
        session.removeAttribute("pendienteMonto");
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Fachada.Eventos.cambioCarrera) || evento.equals(Fachada.Eventos.cambioApuesta)) {
            if (jugador != null) {
                navegador.enviarJSON(armarTablero());
            }        
        }
    }
}
