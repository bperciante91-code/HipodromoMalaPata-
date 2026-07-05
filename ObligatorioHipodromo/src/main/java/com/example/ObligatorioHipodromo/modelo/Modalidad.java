package com.example.ObligatorioHipodromo.modelo;

public abstract class Modalidad {

    public abstract double calcularCosto(double monto);
    // El pago se calcula sobre el monto apostado, no sobre el costo de la apuesta
    // Volvi a delclarar al metodo como abstracto porque estaba mal, la clase base Modalidad tenía un calcularPago() con 
    // implementación propia que mezclaba lógica de Super (ahora se hace ahi), y las subclases lo sobreescribían de forma inconsistente.
    public abstract double calcularPago(double monto, Registro registro);
    // Agregué Nombre como método abstracto porque el tablero del jugador necesita mostrar el nombre de la modalidad de cada apuesta
    public abstract String getNombre();

}
