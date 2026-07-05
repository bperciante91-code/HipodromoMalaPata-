package com.example.ObligatorioHipodromo.modelo;

public class Simple extends Modalidad {

    @Override
    public double calcularCosto(double monto) {
        return monto;
    }

    @Override
    public double calcularPago(double monto, Registro registro) {
        return monto * registro.getDividendo();
    }

    // El nombre de la modalidad es necesario para mostrarlo en el tablero del jugador
    @Override
    public String getNombre() { 
        return "Simple"; 
    }
}
