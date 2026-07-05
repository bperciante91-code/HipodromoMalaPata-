package com.example.ObligatorioHipodromo.modelo;

import java.util.ArrayList;
import java.util.List;

public class SistemaUsuario {
    private List<Usuario> usuarios;
    private List<Usuario> sesionesActivas;

    public SistemaUsuario() {
        this.usuarios = new ArrayList<>();
        this.sesionesActivas = new ArrayList<>();
    }

    public Administrador loginAdministrador(String nombre, String password) throws IngresoInvalidoException {
        Usuario usuario = buscarCredenciales(nombre, password);
        if (!(usuario instanceof Administrador)) throw new IngresoInvalidoException("Acceso denegado");
        if (sesionesActivas.contains(usuario)) throw new IngresoInvalidoException("Usuario ya tiene una sesión activa");
        return (Administrador) usuario;
    }

    public Jugador loginJugador(String nombre, String password) throws IngresoInvalidoException {
        Usuario usuario = buscarCredenciales(nombre, password);
        if (!(usuario instanceof Jugador)) throw new IngresoInvalidoException("Acceso denegado");
        return (Jugador) usuario;
    }

    private Usuario buscarCredenciales(String nombre, String password) throws IngresoInvalidoException {
        for (Usuario usuario : usuarios) {
            if (usuario.getNombreUsuario().equals(nombre) && usuario.getPassword().equals(password)) return usuario;
        }
        throw new IngresoInvalidoException("Acceso denegado");
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void registrarSesion(Usuario usuario) {
        sesionesActivas.remove(usuario);
        sesionesActivas.add(usuario);
    }

    public void liberarSesion(Usuario usuario) {
        sesionesActivas.remove(usuario);
    }

    public List<Usuario> getUsuarios() { return usuarios; }
}
