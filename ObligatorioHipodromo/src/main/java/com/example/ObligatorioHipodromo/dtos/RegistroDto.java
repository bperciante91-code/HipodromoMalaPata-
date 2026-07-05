package com.example.ObligatorioHipodromo.dtos;
import java.util.ArrayList;
import java.util.List;
import com.example.ObligatorioHipodromo.modelo.Registro;
public class RegistroDto {
    private int numero;
    private String nombreCaballo;
    private String dividendo;
    private double totalApostado;
    private int cantidadApuestas;

    public RegistroDto(Registro r) {
        this.numero = r.getNumero();
        this.nombreCaballo = r.getCaballo().getNombre();
        this.dividendo = r.tieneDividendoValido() ? String.format("%.2f", r.getDividendo()) : "S/E";
        this.totalApostado = r.getTotalApostado();
        this.cantidadApuestas = r.getCantidadApuestas();
    }

    public static List<RegistroDto> fromList(List<Registro> list) {
        List<RegistroDto> res = new ArrayList<>();
        for (Registro r : list) res.add(new RegistroDto(r));
        return res;
    }

    public int getNumero() { 
        return numero; 
    }

    public String getNombreCaballo() { 
        return nombreCaballo; 
    }

    public String getDividendo() { 
        return dividendo; 
    }
    
    public double getTotalApostado() { 
        return totalApostado; 
    }

    public int getCantidadApuestas() { 
        return cantidadApuestas; 
    }
}
