package com.example.ObligatorioHipodromo.modelo;

import java.util.ArrayList;
import java.util.List;

public class SistemaApuesta {
    private List<Apuesta> apuestas;
    private List<Modalidad> modalidades;

    public SistemaApuesta() {
        this.apuestas = new ArrayList<>();
        this.modalidades = new ArrayList<>();
        modalidades.add(new Simple());
        modalidades.add(new Triple());
        modalidades.add(new Super());
    }

    public Apuesta registrarApuesta(Jugador jugador, Registro registro,Modalidad modalidad, double monto,Carrera carrera) throws IngresoInvalidoException {
        if (monto < 1) throw new IngresoInvalidoException("Monto inválido");
        if (!carrera.permiteApuestas()) throw new IngresoInvalidoException("Esta carrera ya no recibe apuestas");
        double costo = modalidad.calcularCosto(monto);
        jugador.debitarSaldo(costo);
        Apuesta apuesta = new Apuesta(monto, modalidad, registro, jugador, carrera);
        registro.agregarApuesta(apuesta);
        apuestas.add(apuesta);
        Fachada.getInstance().avisar(Fachada.Eventos.cambioApuesta);
        return apuesta;
    }

    // Método para liquidar las apuestas de una carrera, acreditando el monto ganado a los jugadores
    public void liquidarApuestas(Carrera carrera) {
        Registro ganador = carrera.getGanador();
        for (Apuesta apuesta : apuestas) {
            if (apuesta.esGanadora(ganador)) {
                double pago = apuesta.getModalidad().calcularPago(apuesta.getMonto(), ganador);
                apuesta.cobrar(pago);
            }
        }
        Fachada.getInstance().avisar(Fachada.Eventos.cambioApuesta);
    }

    // Métodos para obtener estadísticas de apuestas por jugador, para mostrar en el tablero del jugador
    public double getTotalApostadoJugador(Jugador jugador) {
        double total = 0;
        for (Apuesta apuesta : apuestas) {
            if (apuesta.getJugador().equals(jugador)) {
                total += apuesta.getMonto();
            }
        }
        return total;
    }

    // Método para obtener el total ganado por un jugador, sumando los montos cobrados de sus apuestas ganadoras
    public double getTotalGanadoJugador(Jugador jugador) {
        double total = 0;
        for (Apuesta apuesta : apuestas) {
            if (apuesta.getJugador().equals(jugador)) {
                total += apuesta.getMontoCobrado();
            }
        }
        return total;
    }

    // Método para obtener el historial de apuestas de un jugador, para mostrar en su tablero
    public List<Apuesta> getApuestasDe(Jugador jugador) {
    List<Apuesta> resultado = new ArrayList<>();
    for (Apuesta apuesta : apuestas) {
        if (apuesta.getJugador().equals(jugador)) {
            resultado.add(apuesta);
        }
    }
    resultado.sort((a, b) -> b.getFecha().compareTo(a.getFecha()));
    return resultado;
}

    // Método para obtener todas las apuestas realizadas en una carrera, para mostrar en el tablero de la carrera
    public List<Apuesta> getApuestasCarrera(Carrera carrera) {
        List<Apuesta> resultado = new ArrayList<>();
        for (Apuesta apuesta : apuestas) {
            for (Registro registro : carrera.getRegistros()) {
                if (apuesta.getRegistro().equals(registro)) {
                    resultado.add(apuesta);
                    break;
                }
            }
        }
        return resultado;
    }

    public List<Modalidad> getModalidades() { 
        return modalidades; 
    }
    
    public List<Apuesta> getApuestas() { 
        return apuestas; 
    }
}
