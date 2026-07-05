package com.example.ObligatorioHipodromo.dtos;

import com.example.ObligatorioHipodromo.modelo.Administrador;

public class AdminDto {
    private String nombreCompleto;

    public AdminDto(Administrador admin) {
        this.nombreCompleto = admin.getNombreCompleto();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
}
