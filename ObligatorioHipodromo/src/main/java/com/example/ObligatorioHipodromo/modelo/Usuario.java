package com.example.ObligatorioHipodromo.modelo;

public abstract class Usuario {

   private String nombreUsuario;
   private String password;
   private String nombreCompleto;

   public Usuario(String nombreUsuario, String password, String nombreCompleto) {
        this.nombreUsuario = nombreUsuario;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
   }
   public String getNombreUsuario() {
        return nombreUsuario;
   }
   public String getPassword() {
        return password;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    @Override
    public String toString() {
        return "Usuario{nombre='" + nombreUsuario + "', nombreCompleto='" + nombreCompleto + "'}";
    }
   
}