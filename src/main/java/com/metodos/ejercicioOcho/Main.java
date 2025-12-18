package com.metodos.ejercicioOcho;

public class Main {
    public static void main(String[] args) {
        Guitarra guitarra = new Guitarra("Fender", 6, true);
        guitarra.mostrarInfo();
        guitarra.afinar();
        guitarra.tocar();
        
        System.out.println();
        Piano piano = new Piano("Yamaha", 88, true);
        piano.mostrarInfo();
        piano.tocar();
        
        System.out.println();
        Bateria bateria = new Bateria("Pearl", 5, 3);
        bateria.mostrarInfo();
        bateria.tocar();
    }
}
