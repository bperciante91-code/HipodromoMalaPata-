package com.example.ObligatorioHipodromo.dtos;
public class JugadorDto {
    private String nombreCompleto;
    private double saldo;
    private double totalApostado;
    private double totalGanado;

    public JugadorDto(String nombreCompleto, double saldo, double totalApostado, double totalGanado) {
        this.nombreCompleto = nombreCompleto; this.saldo = saldo;
        this.totalApostado = totalApostado; this.totalGanado = totalGanado;
    }

    public String getNombreCompleto() { 
        return nombreCompleto; 
    }

    public double getSaldo() { 
        return saldo; 
    }

    public double getTotalApostado() { 
        return totalApostado; 
    }

    public double getTotalGanado() { 
        return totalGanado; 
    }
}
