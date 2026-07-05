package com.example.ObligatorioHipodromo.modelo;

public class Triple extends Modalidad {

    @Override
    public double calcularCosto(double monto) {
        return monto * 1.5;
    }

    @Override
    public double calcularPago(double monto, Registro registro) {
        double factor = registro.getTotalApostado() < 100000 ? 2 : 3;
        return monto * registro.getDividendo() * factor;
    }

    // El nombre de la modalidad es necesario para mostrarlo en el tablero del jugador
    @Override
    public String getNombre() { 
        return "Triple"; 
    }
}
