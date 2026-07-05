package com.example.ObligatorioHipodromo.presentador;


import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import tools.jackson.databind.ObjectMapper;


@Component
@Scope("session")
public class ConexionNavegador {

    private SseEmitter conexionSSE;

    public void conectarSSE() {
        if (conexionSSE != null) cerrarConexion();
        long timeOut = 30 * 60 * 1000;
        conexionSSE = new SseEmitter(timeOut);
    }

    public void cerrarConexion() {
        try {
            if (conexionSSE != null) {
                conexionSSE.complete();
                conexionSSE = null;
            }
        } catch (Exception e) {}
    }

    public SseEmitter getConexionSSE() {
        return conexionSSE;
    }

    public void enviarJSON(Object informacion) {
        try {
            String json = new ObjectMapper().writeValueAsString(informacion);
            if (conexionSSE != null) conexionSSE.send(json);
        } catch (Exception e) {
            cerrarConexion();
        }
    }
}