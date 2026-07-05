package com.example.ObligatorioHipodromo.dtos;
import java.util.ArrayList;
import java.util.List;
import com.example.ObligatorioHipodromo.modelo.Carrera;
public class CarreraFinalizadaDto {
    private int numero;
    private String horaFinalizacion;
    private int cantidadCaballos;
    private double totalApostado;
    private double totalPagado;
    private String caballoGanador;
    private String dividendoFinalGanador;

    public CarreraFinalizadaDto(Carrera c) {
        this.numero = c.getNumero();
        this.horaFinalizacion = c.getHoraFinalizacion() != null 
    ? c.getHoraFinalizacion().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")) : "—";
        this.cantidadCaballos = c.getRegistros().size();
        this.totalApostado = c.getTotalApostado();
        this.totalPagado = c.getTotalPagado();
        this.caballoGanador = c.getGanador() != null ? c.getGanador().getCaballo().getNombre() : "—";
        this.dividendoFinalGanador = c.getGanador() != null ? String.format("%.2f", c.getGanador().getDividendo()) : "—";
    }

    public static List<CarreraFinalizadaDto> fromList(List<Carrera> list) {
        List<CarreraFinalizadaDto> res = new ArrayList<>();
        for (Carrera c : list) res.add(new CarreraFinalizadaDto(c));
        return res;
    }
    
    public int getNumero() { 
        return numero; 
    }

    public String getHoraFinalizacion() { 
        return horaFinalizacion; 
    }

    public int getCantidadCaballos() { 
        return cantidadCaballos; 
    }

    public double getTotalApostado() { 
        return totalApostado; 
    }

    public double getTotalPagado() { 
        return totalPagado; 
    }
    
    public String getCaballoGanador() { 
        return caballoGanador; 
    }

    public String getDividendoFinalGanador() { 
        return dividendoFinalGanador; 
    }
}
