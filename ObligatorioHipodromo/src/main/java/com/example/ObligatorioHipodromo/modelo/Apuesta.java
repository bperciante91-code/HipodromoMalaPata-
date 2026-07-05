package com.example.ObligatorioHipodromo.modelo;

import java.util.Date;

public class Apuesta {
    private double monto;
    private Modalidad modalidad;
    private Registro registro;
    private Jugador jugador;
    private double montoCobrado;
    private Date fecha;
    private Carrera carrera;

    public Apuesta(double monto, Modalidad modalidad, Registro registro, Jugador jugador, Carrera carrera) {
        this.monto = monto;
        this.modalidad = modalidad;
        this.registro = registro;
        this.jugador = jugador;
        this.montoCobrado = 0;
        this.fecha = new Date();
        this.carrera = carrera;
    }

    public double getMonto() { 
        return monto; 
    }

    public Modalidad getModalidad() { 
        return modalidad; 
    }

    public Registro getRegistro() { 
        return registro; 
    }

    public Jugador getJugador() { 
        return jugador; 
    }

    public double getMontoCobrado() { 
        return montoCobrado; 
    }

    public Date getFecha() { 
        return fecha; 
    }

    public Carrera getCarrera() {
        return carrera;
    }

    // Método para cobrar la apuesta, acreditando el monto al jugador
    public void cobrar(double montoPago) {
        this.montoCobrado = montoPago;
        jugador.acreditarSaldo(montoPago);
    }

    public boolean esGanadora(Registro ganador) {
        return registro.equals(ganador);
    }
}