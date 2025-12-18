package com.metodos.ejercicioOcho;

public class Guitarra extends Instrumento {
    private int numeroCuerdas;
    private boolean esElectrica;
    
    public Guitarra(String marca, int numeroCuerdas, boolean esElectrica) {
        super("Guitarra", marca, esElectrica ? "Eléctrica" : "Acústica");
        this.numeroCuerdas = numeroCuerdas;
        this.esElectrica = esElectrica;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Cuerdas: " + numeroCuerdas);
    }
    
    public void tocar() {
        System.out.println("Tocando acordes en guitarra " + tipo);
    }
    
    public void afinar() {
        System.out.println("Afinando " + numeroCuerdas + " cuerdas");
    }
    
    public void hacerSolo() {
        System.out.println("Solo de guitarra!");
    }
}
