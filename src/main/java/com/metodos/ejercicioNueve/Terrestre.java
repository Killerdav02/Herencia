package com.metodos.ejercicioNueve;

public class Terrestre extends Transporte {
    private int numeroRuedas;
    private String tipoCombustible;
    
    public Terrestre(String nombre, int capacidadPasajeros, double velocidadMaxima, 
                    int numeroRuedas, String tipoCombustible) {
        super(nombre, capacidadPasajeros, velocidadMaxima);
        this.numeroRuedas = numeroRuedas;
        this.tipoCombustible = tipoCombustible;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Ruedas: " + numeroRuedas);
        System.out.println("Combustible: " + tipoCombustible);
    }
    
    public void mover() {
        System.out.println(nombre + " moviendose por tierra");
    }
    
    public void detener() {
        System.out.println(nombre + " frenando");
    }
    
    public void acelerar() {
        System.out.println(nombre + " acelerando");
    }
}
