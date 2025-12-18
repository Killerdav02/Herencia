package com.metodos.ejercicioOcho;

public class Bateria extends Instrumento {
    private int numeroPiezas;
    private int numeroPlatillos;
    
    public Bateria(String marca, int numeroPiezas, int numeroPlatillos) {
        super("Batería", marca, "Percusión");
        this.numeroPiezas = numeroPiezas;
        this.numeroPlatillos = numeroPlatillos;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Piezas: " + numeroPiezas);
        System.out.println("Platillos: " + numeroPlatillos);
    }
    
    public void tocar() {
        System.out.println("Tocando ritmos en bateria");
    }
    
    public void afinar() {
        System.out.println("Afinando " + numeroPiezas + " tambores");
    }
    
    public void hacerRedoble() {
        System.out.println("Redoble!");
    }
}
