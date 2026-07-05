package com.example.ObligatorioHipodromo.dtos;
import java.util.ArrayList;
import java.util.List;
import com.example.ObligatorioHipodromo.modelo.Carrera;
public class CarreraDto {
    private int id;
    private int numero;
    private String nombre;
    private String estado;
    private double totalApostado;
    private int cantidadApuestas;
    private int cantidadCaballos;
    private List<RegistroDto> registros;

    public CarreraDto(Carrera c) {
        this.id = c.getId();
        this.numero = c.getNumero();
        this.nombre = c.getNombre();
        this.estado = c.getEstado().name();
        this.totalApostado = c.getTotalApostado();
        this.cantidadApuestas = c.getCantidadApuestas();
        this.cantidadCaballos = c.getRegistros().size();
        this.registros = RegistroDto.fromList(c.getRegistros());
    }

    public static List<CarreraDto> fromList(List<Carrera> list) {
        List<CarreraDto> res = new ArrayList<>();
        for (Carrera c : list) res.add(new CarreraDto(c));
        return res;
    }

    public int getId() { 
        return id; 
    }

    public int getNumero() { 
        return numero; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public String getEstado() { 
        return estado; 
    }

    public double getTotalApostado() { 
        return totalApostado; 
    }

    public int getCantidadApuestas() { 
        return cantidadApuestas; 
    }

    public int getCantidadCaballos() { 
        return cantidadCaballos; 
    }

    public List<RegistroDto> getRegistros() { 
        return registros; 
    }
}
