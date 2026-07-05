package com.example.ObligatorioHipodromo.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.ObligatorioHipodromo.modelo.IngresoInvalidoException;


@RestControllerAdvice
public class ManejadorGlobalDeExcepciones {

    @ExceptionHandler(IngresoInvalidoException.class)
    public ResponseEntity<String> manejarException(IngresoInvalidoException ex) {
        
       return ResponseEntity.status(299).body(ex.getMessage());
    }

}
