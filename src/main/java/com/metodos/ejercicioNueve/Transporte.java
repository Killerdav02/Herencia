package com.metodos.ejercicioNueve;

public class Transporte {
    protected String nombre;
    protected int capacidadPasajeros;
    protected double velocidadMaxima;
    
    public Transporte(String nombre, int capacidadPasajeros, double velocidadMaxima) {
        this.nombre = nombre;
        this.capacidadPasajeros = capacidadPasajeros;
        this.velocidadMaxima = velocidadMaxima;
    }
    
    public void mover() {
        System.out.println(nombre + " moviendose");
    }
    
    public void detener() {
        System.out.println(nombre + " detenido");
    }
    
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Capacidad: " + capacidadPasajeros);
        System.out.println("Velocidad max: " + velocidadMaxima + " km/h");
    }
}
