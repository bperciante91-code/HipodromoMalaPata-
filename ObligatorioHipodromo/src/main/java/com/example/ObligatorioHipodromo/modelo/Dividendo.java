package com.example.ObligatorioHipodromo.modelo;

public class Dividendo {
    private double valor;

    public Dividendo() {
        this.valor = -1;
    }

    public void recalcular(double totalCarrera, double totalCaballo, double comision) {
        //Si hay caballo que no tenga apuestas, el dividendo es inválido
        if (totalCaballo <= 0) {
            this.valor = -1;
            return;
        }
        double montoARepartir = totalCarrera * (1 - comision);
        double nuevo = montoARepartir / totalCaballo;
        this.valor = nuevo > 1 ? nuevo : -1;
    }

    public boolean esValido() {
        return valor > 1;
    }

    public double getValor() {
        return valor;
    }
}
