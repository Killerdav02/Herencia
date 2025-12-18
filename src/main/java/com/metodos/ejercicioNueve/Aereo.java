package com.metodos.ejercicioNueve;

public class Aereo extends Transporte {
    private double altitudMaxima;
    private String tipoMotor;
    
    public Aereo(String nombre, int capacidadPasajeros, double velocidadMaxima, 
                double altitudMaxima, String tipoMotor) {
        super(nombre, capacidadPasajeros, velocidadMaxima);
        this.altitudMaxima = altitudMaxima;
        this.tipoMotor = tipoMotor;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Altitud max: " + altitudMaxima + " m");
        System.out.println("Motor: " + tipoMotor);
    }
    
    public void mover() {
        System.out.println(nombre + " volando");
    }
    
    public void detener() {
        System.out.println(nombre + " aterrizando");
    }
    
    public void despegar() {
        System.out.println(nombre + " despegando");
    }
}
