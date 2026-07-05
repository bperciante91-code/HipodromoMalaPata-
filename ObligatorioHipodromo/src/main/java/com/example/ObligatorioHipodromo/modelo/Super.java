package com.example.ObligatorioHipodromo.modelo;

public class Super extends Modalidad {

    @Override
    public double calcularCosto(double monto) {
        return monto * 2;
    }
	// El pago se calcula sobre el monto apostado, no sobre el costo de la apuesta
    @Override
    public double calcularPago(double monto, Registro registro) {
        double factor = registro.getDividendo() >= 2 ? 3 : 4;
        return monto * registro.getDividendo() * factor;
    }

	// El nombre de la modalidad es necesario para mostrarlo en el tablero del jugador
    @Override
    public String getNombre() { 
		return "Super"; 
	}
}
