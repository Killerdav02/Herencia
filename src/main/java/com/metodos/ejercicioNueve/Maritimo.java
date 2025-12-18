package com.metodos.ejercicioNueve;

public class Maritimo extends Transporte {
    private double eslora;  // Longitud del barco
    private String tipoPropulsion;
    
    public Maritimo(String nombre, int capacidadPasajeros, double velocidadMaxima, 
                   double eslora, String tipoPropulsion) {
        super(nombre, capacidadPasajeros, velocidadMaxima);
        this.eslora = eslora;
        this.tipoPropulsion = tipoPropulsion;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Eslora: " + eslora + " m");
        System.out.println("Propulsion: " + tipoPropulsion);
    }
    
    public void mover() {
        System.out.println(nombre + " navegando");
    }
    
    public void detener() {
        System.out.println(nombre + " anclando");
    }
    
    public void zarpar() {
        System.out.println(nombre + " zarpando");
    }
}
