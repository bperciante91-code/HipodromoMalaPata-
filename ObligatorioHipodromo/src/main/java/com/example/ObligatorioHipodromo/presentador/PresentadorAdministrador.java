package com.example.ObligatorioHipodromo.presentador;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.SessionScope;

import jakarta.servlet.http.HttpSession;

import com.example.ObligatorioHipodromo.dtos.*;
import com.example.ObligatorioHipodromo.modelo.*;
import com.example.ObligatorioHipodromo.observador.Observable;
import com.example.ObligatorioHipodromo.observador.Observador;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/admin")
@SessionScope
public class PresentadorAdministrador implements Observador {

    private final Fachada fachada;
    private Administrador admin;
    private Jornada jornadaActual;
    private Carrera carreraSeleccionada;
    private ConexionNavegador navegador;

    public PresentadorAdministrador(Fachada fachada, ConexionNavegador navegador) {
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
        admin = (Administrador) session.getAttribute("admin");
        if (admin == null) throw new IngresoInvalidoException("No hay sesión activa");
        if (jornadaActual == null) {
            jornadaActual = fachada.getJornadaActual();  
        }
        
        carreraSeleccionada = null;
        fachada.agregarObservador(this);
        Commands commands = Commands.create(nombreAdmin());
        
        if (jornadaActual != null){
            commands.add(tableroJornada());
        } else commands.add(new Command("mensajeError", "No hay jornadas definidas"));
        return commands;
    }
    
    @PostMapping("/salir")
    public Commands salir() {
        fachada.quitarObservador(this);
        navegador.cerrarConexion();
        return null;
    }

    @PostMapping("/jornada/anterior")
    public Commands jornadaAnterior() throws IngresoInvalidoException {
        Jornada anterior = fachada.getJornadaAnterior(jornadaActual);
        if (anterior == null) throw new IngresoInvalidoException("No hay jornada anterior");
        jornadaActual = anterior;
        return Commands.create(new Command("tableroJornada", new JornadaDto(jornadaActual, fachada.getComision())));
    }

    @PostMapping("/jornada/siguiente")
    public Commands jornadaSiguiente() throws IngresoInvalidoException {
        Jornada siguiente = fachada.getJornadaSiguiente(jornadaActual);
        if (siguiente == null) throw new IngresoInvalidoException("No hay jornada siguiente");
        jornadaActual = siguiente;
        return Commands.create(new Command("tableroJornada", new JornadaDto(jornadaActual, fachada.getComision())));
    }

    @PostMapping("/carrera/seleccionar")
    public Commands seleccionarCarrera(@RequestParam int carreraId) throws IngresoInvalidoException {
        carreraSeleccionada = buscarCarrera(carreraId);
        if (carreraSeleccionada == null) throw new IngresoInvalidoException("No hay carrera seleccionada");
        return Commands.create(new Command("datosCarrera", new CarreraDto(carreraSeleccionada)));
    }

    @PostMapping("/carrera/abrir")
    public Commands abrirCarrera() throws IngresoInvalidoException {
        fachada.abrirCarrera(carreraSeleccionada);
        return Commands.create(new Command("datosCarrera", new CarreraDto(carreraSeleccionada)));
    }

    @PostMapping("/carrera/cerrar")
    public Commands cerrarCarrera() throws IngresoInvalidoException {
        fachada.cerrarCarrera(carreraSeleccionada);
        return Commands.create(new Command("datosCarrera", new CarreraDto(carreraSeleccionada)));
    }

    @PostMapping("/carrera/finalizar")
    public Commands finalizarCarrera(@RequestParam int numeroRegistroGanador) throws IngresoInvalidoException {
        Registro ganador = buscarRegistro(carreraSeleccionada, numeroRegistroGanador);
        if (ganador == null) throw new IngresoInvalidoException("Debe indicar el caballo ganador de la carrera");
        fachada.finalizarCarrera(carreraSeleccionada, ganador);
        return Commands.create(new Command("tableroJornada", new JornadaDto(jornadaActual, fachada.getComision())));
    }

    private Command nombreAdmin() {
        return new Command("nombreAdmin", admin.getNombreCompleto());
    }

    private Command tableroJornada() {
        return new Command("tableroJornada", new JornadaDto(jornadaActual, fachada.getComision()));
    }
    private Carrera buscarCarrera(int id) {
        for (Carrera c : jornadaActual.getCarreras()) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    private Registro buscarRegistro(Carrera carrera, int numero) {
        for (Registro r : carrera.getRegistros()) {
            if (r.getNumero() == numero) return r;
        }
        return null;
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Fachada.Eventos.cambioCarrera)) {
            if (jornadaActual != null) {
                navegador.enviarJSON(Commands.create(
                    new Command("datosCarrera", new CarreraDto(carreraSeleccionada))
                ));
            } else {
                navegador.enviarJSON(Commands.create(tableroJornada()));
            }
        }
    }
}


