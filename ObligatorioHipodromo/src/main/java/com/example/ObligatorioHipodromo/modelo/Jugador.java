package com.example.ObligatorioHipodromo.modelo;

public class Jugador extends Usuario {
    private double saldo;

    public Jugador(String nombreUsuario, String password, String nombreCompleto, double saldo) {
        super(nombreUsuario, password, nombreCompleto);
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void debitarSaldo(double costo) throws IngresoInvalidoException {
        if (costo > saldo) throw new IngresoInvalidoException("Saldo insuficiente");
        saldo -= costo;
    }

    // Método para acreditar saldo al jugador, después de ganar una apuesta
    public void acreditarSaldo(double monto) {
        saldo += monto;
    }
}
