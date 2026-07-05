package com.example.ObligatorioHipodromo.modelo;
import java.sql.Date;
import java.util.ArrayList;

public class Jornada {
    private Date fecha;
    private ArrayList<Carrera> carreras;

    public Jornada(Date fecha) {
        this.fecha = fecha;
        this.carreras = new ArrayList<>();
    }

    public Date getFecha() { return fecha; }
    public ArrayList<Carrera> getCarreras() { return carreras; }
    
    public void agregarCarrera(Carrera carrera) {
        carreras.add(carrera);
    }
}
