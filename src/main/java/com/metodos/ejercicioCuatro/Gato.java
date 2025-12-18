package com.metodos.ejercicioCuatro;

public class Gato extends Animal {
    private String colorPelaje;
    
    public Gato(String nombre, int edad, String colorPelaje) {
        super(nombre, edad, "Felino");
        this.colorPelaje = colorPelaje;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Color: " + colorPelaje);
    }
    
    public void maullar() {
        System.out.println(nombre + ": Miau miau!");
    }
    
    public void arañar() {
        System.out.println(nombre + " arañando");
    }
}
