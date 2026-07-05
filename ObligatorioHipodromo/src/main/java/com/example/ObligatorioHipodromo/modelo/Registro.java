package com.example.ObligatorioHipodromo.modelo;

import java.util.ArrayList;
import java.util.List;

public class Registro {
    private int numero;
    private Caballo caballo;
    private Dividendo dividendo;
    private List<Apuesta> apuestas;

    public Registro(int numero, Caballo caballo) {
        this.numero = numero;
        this.caballo = caballo;
        this.dividendo = new Dividendo();
        this.apuestas = new ArrayList<>();
    }

    public void agregarApuesta(Apuesta apuesta) {
        apuestas.add(apuesta);
    }

    public void recalcularDividendo(double totalCarrera, double comision) {
        dividendo.recalcular(totalCarrera, getTotalApostado(), comision);
    }

    public double getTotalApostado() {
        double total = 0;
        for (Apuesta apuesta : apuestas) {
            total += apuesta.getMonto();
        }
        return total;
    }

    public double getTotalPagado() {
        double total = 0;
        for (Apuesta apuesta : apuestas) {
            total += apuesta.getMontoCobrado();
        }
        return total;
    }

    public int getCantidadApuestas() {
        return apuestas.size();
    }

    public boolean tieneDividendoValido() {
        return dividendo.esValido();
    }

    public double getDividendo() {
        return dividendo.getValor();
    }

    public int getNumero() { return numero; }
    public Caballo getCaballo() { return caballo; }
    public List<Apuesta> getApuestas() { return apuestas; }
}
