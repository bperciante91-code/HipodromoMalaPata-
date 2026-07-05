package com.example.ObligatorioHipodromo.dtos;
import com.example.ObligatorioHipodromo.modelo.Modalidad;
import com.example.ObligatorioHipodromo.modelo.Registro;
public class ConfirmacionApuestaDto {
    private int numeroCarrera;
    private String nombreCarrera;
    private int numeroCaballo;
    private String nombreCaballo;
    private String dividendoActual;
    private double montoApostado;
    private String tipoApuesta;
    private double montoADebitar;
    private double montoPotencialGanancia;

    public ConfirmacionApuestaDto(int numC, String nomC, Registro r, Modalidad m, double monto) {
        this.numeroCarrera = numC; this.nombreCarrera = nomC;
        this.numeroCaballo = r.getNumero();
        this.nombreCaballo = r.getCaballo().getNombre();
        this.dividendoActual = r.tieneDividendoValido() ? String.format("%.2f", r.getDividendo()) : "S/E";
        this.montoApostado = monto;
        this.tipoApuesta = m.getNombre();
        this.montoADebitar = m.calcularCosto(monto);
        this.montoPotencialGanancia = r.tieneDividendoValido() ? m.calcularPago(monto, r) : 0;
    }

    public int getNumeroCarrera() { 
        return numeroCarrera; 
    }

    public String getNombreCarrera() { 
        return nombreCarrera; 
    }

    public int getNumeroCaballo() { 
        return numeroCaballo; 
    }

    public String getNombreCaballo() { 
        return nombreCaballo; 
    }

    public String getDividendoActual() { 
        return dividendoActual; 
    }

    public double getMontoApostado() { 
        return montoApostado; 
    }

    public String getTipoApuesta() { 
        return tipoApuesta; 
    }

    public double getMontoADebitar() { 
        return montoADebitar; 
    }
    
    public double getMontoPotencialGanancia() { 
        return montoPotencialGanancia; 
    }
}
