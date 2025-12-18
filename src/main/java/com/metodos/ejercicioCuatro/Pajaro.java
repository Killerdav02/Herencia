package com.metodos.ejercicioCuatro;

public class Pajaro extends Animal {
    private boolean puedeVolar;
    
    public Pajaro(String nombre, int edad, boolean puedeVolar) {
        super(nombre, edad, "Ave");
        this.puedeVolar = puedeVolar;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Vuela: " + (puedeVolar ? "Si" : "No"));
    }
    
    public void cantar() {
        System.out.println(nombre + ": Pio pio!");
    }
    
    public void volar() {
        if (puedeVolar) {
            System.out.println(nombre + " volando");
        } else {
            System.out.println(nombre + " no vuela");
        }
    }
}
