package com.example.ObligatorioHipodromo.dtos;
import java.util.ArrayList;
import java.util.List;
import com.example.ObligatorioHipodromo.modelo.Apuesta;
public class ApuestaDto {
    private String fecha;
    private int numeroCarrera;
    private String nombreCarrera;
    private int numeroCaballo;
    private String nombreCaballo;
    private double montoApostado;
    private String tipoApuesta;
    private double montoCobrado;
    private String dividendoFinal;
    private String estado;

    public ApuestaDto(Apuesta a, String nombreCarrera, int numeroCarrera) {
        this.fecha = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(a.getFecha());
        this.numeroCarrera = numeroCarrera;
        this.nombreCarrera = nombreCarrera;
        this.numeroCaballo = a.getRegistro().getNumero();
        this.nombreCaballo = a.getRegistro().getCaballo().getNombre();
        this.montoApostado = a.getMonto();
        this.tipoApuesta = a.getModalidad().getNombre();
        this.montoCobrado = a.getMontoCobrado();
        this.dividendoFinal = a.getRegistro().tieneDividendoValido() ? String.format("%.2f", a.getRegistro().getDividendo()) : "—";
        this.estado = a.getMontoCobrado() > 0 ? "FINALIZADA" : "POR CORRER";
    }

    public static List<ApuestaDto> fromList(List<Apuesta> list, String nombreCarrera, int numeroCarrera) {
        List<ApuestaDto> res = new ArrayList<>();
        for (Apuesta a : list) res.add(new ApuestaDto(a, nombreCarrera, numeroCarrera));
        return res;
    }

    public String getFecha() { 
        return fecha; 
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

    public double getMontoApostado() { 
        return montoApostado; 
    }

    public String getTipoApuesta() { 
        return tipoApuesta; 
    }

    public double getMontoCobrado() { 
        return montoCobrado; 
    }

    public String getDividendoFinal() { 
        return dividendoFinal; 
    }

    public String getEstado() { 
        return estado; 
    }

}
