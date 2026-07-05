package com.example.ObligatorioHipodromo.modelo;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class SistemaHipodromo {
    private Hipodromo hipodromo;
    private List<Jornada> jornadas;

    public SistemaHipodromo(Hipodromo hipodromo) {
        this.hipodromo = hipodromo;
        this.jornadas = new ArrayList<>();
    }

    public Carrera crearCarrera(Date fecha, String nombre) {
        Jornada jornada = getOCrearJornada(fecha);
        int numero = jornada.getCarreras().size() + 1;
        Carrera carrera = new Carrera(numero, nombre);
        jornada.agregarCarrera(carrera);
        return carrera;
    }

    public Registro agregarCaballoACarrera(Carrera carrera, Caballo caballo, int numero) {
        Registro registro = new Registro(numero, caballo);
        carrera.agregarRegistro(registro);
        return registro;
    }

    public void abrirCarrera(Carrera carrera) throws IngresoInvalidoException {
        carrera.abrir();
        Fachada.getInstance().avisar(Fachada.Eventos.cambioCarrera);
    }

    public void cerrarCarrera(Carrera carrera) throws IngresoInvalidoException {
        carrera.cerrar();
        Fachada.getInstance().avisar(Fachada.Eventos.cambioCarrera);
    }

    public void finalizarCarrera(Carrera carrera, Registro ganador) throws IngresoInvalidoException {
        carrera.finalizar(ganador);
        Fachada.getInstance().avisar(Fachada.Eventos.cambioCarrera);
    }

    public void recalcularDividendos(Carrera carrera) {
        carrera.recalcularDividendos(hipodromo.getComision());
        Fachada.getInstance().avisar(Fachada.Eventos.cambioCarrera);
    }

    public Jornada getOCrearJornada(Date fecha) {
        for (Jornada jornada : jornadas) {
            if (jornada.getFecha().equals(fecha)) {
                return jornada;
            }
        }
        Jornada nueva = new Jornada(fecha);
        jornadas.add(nueva);
        // Mantener las jornadas ordenadas por fecha para facilitar la navegación
        jornadas.sort((a, b) -> a.getFecha().compareTo(b.getFecha()));
        return nueva;
    }

    public Jornada getJornadaActual() {
        Date hoy = new Date(System.currentTimeMillis());
        Jornada actual = null;
        for (Jornada jornada : jornadas) {
            if (!jornada.getFecha().after(hoy)) {
                if (actual == null || jornada.getFecha().after(actual.getFecha())) {
                    actual = jornada;
                }
            }
        }
        return actual;
    }

    public Jornada getJornadaSiguiente(Jornada jornada) {
        int index = jornadas.indexOf(jornada);
        // Si el índice es válido y no es la última jornada, devuelve la siguiente
        if (index >= 0 && index < jornadas.size() - 1) return jornadas.get(index + 1);
        return null;
    }

    public Jornada getJornadaAnterior(Jornada jornada) {
        int index = jornadas.indexOf(jornada);
        if (index > 0) return jornadas.get(index - 1);
        return null;
    }

    public double getComision() { 
        return hipodromo.getComision(); 
    }

    public List<Jornada> getJornadas() { 
        return jornadas; 
    }
}
