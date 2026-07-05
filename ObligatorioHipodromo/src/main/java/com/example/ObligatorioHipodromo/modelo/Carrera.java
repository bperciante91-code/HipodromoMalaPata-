package com.example.ObligatorioHipodromo.modelo;

import java.util.ArrayList;
import java.time.LocalTime;

public class Carrera {
    private int id;
    private static int ultimoId = 1;
    private int numero;
    private String nombre;
    private Estado estado;
    private ArrayList<Registro> registros;
    private Registro ganador;
    private LocalTime horaFinalizacion;

    public Carrera(int numero, String nombre) {
        this.id = ultimoId++;
        this.numero = numero;
        this.nombre = nombre;
        this.estado = Estado.DEFINIDA;
        this.registros = new ArrayList<>();
        this.ganador = null;
        this.horaFinalizacion = null;
    }

    public void abrir() throws IngresoInvalidoException {
        if (estado != Estado.DEFINIDA) throw new IngresoInvalidoException("No se puede abrir esta carrera.");
        estado = Estado.ABIERTA;
    }

    public void cerrar() throws IngresoInvalidoException {
        if (estado != Estado.ESTABLE) throw new IngresoInvalidoException("No es posible cerrar esta carrera");
        estado = Estado.CERRADA;
    }

    public void finalizar(Registro ganador) throws IngresoInvalidoException {
        if (ganador == null) throw new IngresoInvalidoException("Debe indicar el caballo ganador de la carrera");
        if (estado != Estado.CERRADA) throw new IngresoInvalidoException("No se puede finalizar esta carrera");
        estado = Estado.FINALIZADA;
        this.ganador = ganador;
        this.horaFinalizacion = LocalTime.now();
    }

    public void agregarRegistro(Registro registro) {
        registros.add(registro);
    }

    public void recalcularDividendos(double comision) {
        double totalCarrera = getTotalApostado();
        for (Registro registro : registros) {
            registro.recalcularDividendo(totalCarrera, comision);
        }
        actualizarEstadoSegunDividendos();
    }

    private void actualizarEstadoSegunDividendos() {
        if (estado != Estado.ABIERTA && estado != Estado.ESTABLE) return;
        estado = todosLosDividendosSonValidos() ? Estado.ESTABLE : Estado.ABIERTA;
    }

    private boolean todosLosDividendosSonValidos() {
        if (registros.isEmpty()) return false;
        for (Registro registro : registros) {
            if (!registro.tieneDividendoValido()) return false;
        }
        return true;
    }

    public boolean permiteApuestas() {
        return estado == Estado.ABIERTA || estado == Estado.ESTABLE;
    }

    public double getTotalApostado() {
        double total = 0;
        for (Registro registro : registros) total += registro.getTotalApostado();
        return total;
    }

    public double getTotalPagado() {
        double total = 0;
        for (Registro registro : registros) total += registro.getTotalPagado();
        return total;
    }

    public int getCantidadApuestas() {
        int cantidad = 0;
        for (Registro registro : registros) cantidad += registro.getCantidadApuestas();
        return cantidad;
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

    public Estado getEstado() { 
        return estado; 
    }

    public ArrayList<Registro> getRegistros() { 
        return registros; 
    }

    public Registro getGanador() { 
        return ganador; 
    }

    public LocalTime getHoraFinalizacion() { 
        return horaFinalizacion; 
    }
}