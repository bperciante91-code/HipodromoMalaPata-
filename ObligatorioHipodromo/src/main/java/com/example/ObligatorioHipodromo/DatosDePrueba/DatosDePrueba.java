package com.example.ObligatorioHipodromo.DatosDePrueba;

import java.sql.Date;
import java.util.Calendar;

import com.example.ObligatorioHipodromo.modelo.Administrador;
import com.example.ObligatorioHipodromo.modelo.Caballo;
import com.example.ObligatorioHipodromo.modelo.Carrera;
import com.example.ObligatorioHipodromo.modelo.Fachada;
import com.example.ObligatorioHipodromo.modelo.IngresoInvalidoException;
import com.example.ObligatorioHipodromo.modelo.Jugador;
import com.example.ObligatorioHipodromo.modelo.Modalidad;
import com.example.ObligatorioHipodromo.modelo.Registro;

public class DatosDePrueba {

    public static void cargar(Fachada fachada) throws IngresoInvalidoException {

        // ── Fechas ──
        Calendar cal = Calendar.getInstance();
        Date hoy = new Date(cal.getTime().getTime());

        cal.add(Calendar.DAY_OF_MONTH, -7);
        Date semanaAtras = new Date(cal.getTime().getTime());

        cal.add(Calendar.DAY_OF_MONTH, 14);
        Date semanaSiguiente = new Date(cal.getTime().getTime());

        // ── Administradores (mínimo 2, a1 con datos exactos de la letra) ──
        Administrador a1 = new Administrador("a1", "a1", "Usuario Administrador");
        Administrador a2 = new Administrador("a2", "a2", "Facundo Pagani");
        Administrador a3 = new Administrador("a3", "a3", "Bruno Perciante");

        fachada.agregarUsuario(a1);
        fachada.agregarUsuario(a2);
        fachada.agregarUsuario(a3);

        // ── Jugadores (mínimo 2, j1 con saldo 2000 exacto de la letra) ──
        // j1 tiene poco saldo a propósito para probar el curso alternativo "Saldo insuficiente"
        Jugador j1 = new Jugador("j1", "j1", "Usuario Jugador", 2000);
        Jugador j2 = new Jugador("j2", "j2", "Luis García", 150000);
        Jugador j3 = new Jugador("j3", "j3", "Carlos López", 120000);
        Jugador j4 = new Jugador("j4", "j4", "María González", 90000);
        Jugador j5 = new Jugador("j5", "j5", "Pedro Rodríguez", 80000);

        fachada.agregarUsuario(j1);
        fachada.agregarUsuario(j2);
        fachada.agregarUsuario(j3);
        fachada.agregarUsuario(j4);
        fachada.agregarUsuario(j5);

        // ── Caballos ──
        Caballo c1 = new Caballo("Relámpago");
        Caballo c2 = new Caballo("Tormenta");
        Caballo c3 = new Caballo("Veloz");
        Caballo c4 = new Caballo("Trueno");
        Caballo c5 = new Caballo("Pampa");
        Caballo c6 = new Caballo("Brisa");
        Caballo c7 = new Caballo("Ventarrón");

        // ── 3 carreras hoy en estado DEFINIDA (sin apuestas) ──
        Carrera carrera1 = fachada.crearCarrera(hoy, "Gran Premio");
        fachada.agregarCaballoACarrera(carrera1, c1, 1);
        fachada.agregarCaballoACarrera(carrera1, c2, 2);
        fachada.agregarCaballoACarrera(carrera1, c3, 3);

        Carrera carrera2 = fachada.crearCarrera(hoy, "Copa de Oro");
        fachada.agregarCaballoACarrera(carrera2, c4, 1);
        fachada.agregarCaballoACarrera(carrera2, c5, 2);
        fachada.agregarCaballoACarrera(carrera2, c6, 3);

        Carrera carrera3 = fachada.crearCarrera(hoy, "Premio Nacional");
        fachada.agregarCaballoACarrera(carrera3, c1, 1);
        fachada.agregarCaballoACarrera(carrera3, c7, 2);
        fachada.agregarCaballoACarrera(carrera3, c5, 3);

        // ── Modalidades disponibles ──
        Modalidad simple = fachada.getModalidades().get(0); // Simple
        Modalidad triple = fachada.getModalidades().get(1); // Triple
        Modalidad super_ = fachada.getModalidades().get(2); // Super

        // ── Jugadores para apuestas en carreras pasadas ──
        // j1 no participa porque tiene poco saldo (2000) y las apuestas consumen más
        Jugador[] jugadores = {j2, j3, j4, j5};

        // ── Carrera 4: semana anterior, estado CERRADA ──
        // 3 caballos, 12 apuestas por caballo con distintas modalidades
        // Dividendos variados para que se vea bien en el tablero
        Carrera carrera4 = fachada.crearCarrera(semanaAtras, "Clásico del Sur");
        Registro r4c1 = fachada.agregarCaballoACarrera(carrera4, c1, 1); // Relámpago
        Registro r4c2 = fachada.agregarCaballoACarrera(carrera4, c2, 2); // Tormenta
        Registro r4c3 = fachada.agregarCaballoACarrera(carrera4, c3, 3); // Veloz
        fachada.abrirCarrera(carrera4);

        // Apuestas balanceadas para que todos los dividendos sean válidos (> 1)
        // y la carrera pueda pasar a ESTABLE y luego cerrarse
        for (int i = 0; i < 12; i++) {
            Jugador jug = jugadores[i % 4];
            fachada.registrarApuesta(jug, r4c1, simple, 1000, carrera4);
            fachada.registrarApuesta(jug, r4c2, triple, 800,  carrera4);
            fachada.registrarApuesta(jug, r4c3, simple, 600,  carrera4);
        }
        fachada.cerrarCarrera(carrera4);

        // ── Carrera 5: semana anterior, estado CERRADA ──
        // Apuestas más concentradas para generar dividendos interesantes
        Carrera carrera5 = fachada.crearCarrera(semanaAtras, "Premio del Litoral");
        Registro r5c1 = fachada.agregarCaballoACarrera(carrera5, c4, 1); // Trueno
        Registro r5c2 = fachada.agregarCaballoACarrera(carrera5, c5, 2); // Pampa
        Registro r5c3 = fachada.agregarCaballoACarrera(carrera5, c6, 3); // Brisa
        Registro r5c4 = fachada.agregarCaballoACarrera(carrera5, c7, 4); // Ventarrón
        fachada.abrirCarrera(carrera5);

        // Apuestas con modalidades mixtas y montos distintos
        // para que los dividendos sean diferentes entre sí
        for (int i = 0; i < 10; i++) {
            Jugador jug = jugadores[i % 4];
            fachada.registrarApuesta(jug, r5c1, simple, 2000, carrera5); // más apostado → dividendo más bajo
            fachada.registrarApuesta(jug, r5c2, simple, 1500, carrera5);
            fachada.registrarApuesta(jug, r5c3, triple, 500,  carrera5); // menos apostado → dividendo más alto
            fachada.registrarApuesta(jug, r5c4, super_, 300,  carrera5);
        }
        fachada.cerrarCarrera(carrera5);

        // ── 1 carrera semana siguiente en estado DEFINIDA ──
        Carrera carrera6 = fachada.crearCarrera(semanaSiguiente, "Copa del Futuro");
        fachada.agregarCaballoACarrera(carrera6, c1, 1);
        fachada.agregarCaballoACarrera(carrera6, c2, 2);
        fachada.agregarCaballoACarrera(carrera6, c3, 3);
        fachada.agregarCaballoACarrera(carrera6, c4, 4);
    }
}