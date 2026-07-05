package com.example.ObligatorioHipodromo.modelo;

import java.sql.Date;
import java.util.List;

import com.example.ObligatorioHipodromo.observador.Observable;

public class Fachada extends Observable {

    public enum Eventos {
        cambioCarrera,
        cambioApuesta
    }

    private static Fachada instancia;
    private SistemaUsuario sistemaUsuario;
    private SistemaHipodromo sistemaHipodromo;
    private SistemaApuesta sistemaApuesta;

    public Fachada() {
        this.sistemaUsuario = new SistemaUsuario();
        this.sistemaHipodromo = new SistemaHipodromo(new Hipodromo());
        this.sistemaApuesta = new SistemaApuesta();
    }

    public static Fachada getInstance() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    // ── Usuarios ──
    public Administrador loginAdministrador(String nombre, String password) throws IngresoInvalidoException {
        return sistemaUsuario.loginAdministrador(nombre, password);
    }

    public Jugador loginJugador(String nombre, String password) throws IngresoInvalidoException {
        return sistemaUsuario.loginJugador(nombre, password);

    }

    public void registrarSesion(Usuario usuario) {
        sistemaUsuario.registrarSesion(usuario);
    }

    public void liberarSesion(Usuario usuario) {
        sistemaUsuario.liberarSesion(usuario);
    }

    public void agregarUsuario(Usuario usuario) {
        sistemaUsuario.agregarUsuario(usuario);
    }

    // ── Hipódromo ──
    public Carrera crearCarrera(Date fecha, String nombre) {
        return sistemaHipodromo.crearCarrera(fecha, nombre);
    }

    public Registro agregarCaballoACarrera(Carrera carrera, Caballo caballo, int numero) {
        return sistemaHipodromo.agregarCaballoACarrera(carrera, caballo, numero);
    }

    public void abrirCarrera(Carrera carrera) throws IngresoInvalidoException {
        sistemaHipodromo.abrirCarrera(carrera);
    }

    public void cerrarCarrera(Carrera carrera) throws IngresoInvalidoException {
        sistemaHipodromo.cerrarCarrera(carrera);
    }

    public void finalizarCarrera(Carrera carrera, Registro ganador) throws IngresoInvalidoException {
        sistemaHipodromo.finalizarCarrera(carrera, ganador);
        // Al finalizar la carrera, se liquidan las apuestas y se acreditan los premios a los jugadores ganadores
        sistemaApuesta.liquidarApuestas(carrera);
    }

    public Jornada getJornadaActual() {
        return sistemaHipodromo.getJornadaActual();
    }

    public Jornada getJornadaSiguiente(Jornada jornada) {
        return sistemaHipodromo.getJornadaSiguiente(jornada);
    }

    public Jornada getJornadaAnterior(Jornada jornada) {
        return sistemaHipodromo.getJornadaAnterior(jornada);
    }

    // Método para obtener todas las jornadas del hipódromo, para mostrar en el menú de navegación
    public List<Jornada> getJornadas() { 
        return sistemaHipodromo.getJornadas(); 
    }

    // ── Apuestas ──
    public Apuesta registrarApuesta(Jugador jugador, Registro registro,Modalidad modalidad, double monto,Carrera carrera) throws IngresoInvalidoException {
        Apuesta apuesta = sistemaApuesta.registrarApuesta(jugador, registro, modalidad, monto, carrera);
        sistemaHipodromo.recalcularDividendos(carrera);
        return apuesta;
    }

    public List<Apuesta> getApuestasDe(Jugador jugador) {
        return sistemaApuesta.getApuestasDe(jugador);
    }

    public List<Modalidad> getModalidades() {
        return sistemaApuesta.getModalidades();
    }

    public double getComision() { 
        return sistemaHipodromo.getComision(); 
    }

    // Método para obtener el total apostado por un jugador, sumando el monto de todas sus apuestas, para mostrar en el tablero del jugador
    public double getTotalApostadoJugador(Jugador jugador) { 
        return sistemaApuesta.getTotalApostadoJugador(jugador); 
    }

    // Método para obtener el total ganado por un jugador, sumando los montos cobrados de sus apuestas ganadoras    
    public double getTotalGanadoJugador(Jugador jugador) { 
        return sistemaApuesta.getTotalGanadoJugador(jugador); 
    }
    // Método para obtener todas las apuestas realizadas en una carrera, para mostrar en el tablero de la carrera
    public List<Apuesta> getApuestasCarrera(Carrera carrera) { 
        return sistemaApuesta.getApuestasCarrera(carrera); 
    }
}
