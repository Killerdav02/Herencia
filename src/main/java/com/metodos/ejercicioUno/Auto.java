package com.metodos.ejercicioUno;

public class Auto extends Vehiculo {
    private int numeroPuertas;
    
    public Auto(String marca, String modelo, int año, int numeroPuertas) {
        super(marca, modelo, año);
        this.numeroPuertas = numeroPuertas;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Puertas: " + numeroPuertas);
    }
    
    public void abrirMaletero() {
        System.out.println("Maletero abierto");
    }
}
