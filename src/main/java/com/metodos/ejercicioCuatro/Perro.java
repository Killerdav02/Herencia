package com.metodos.ejercicioCuatro;

public class Perro extends Animal {
    private String raza;
    
    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad, "Canino");
        this.raza = raza;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Raza: " + raza);
    }
    
    public void ladrar() {
        System.out.println(nombre + ": Guau guau!");
    }
    
    public void traerPelota() {
        System.out.println(nombre + " trae la pelota");
    }
}
