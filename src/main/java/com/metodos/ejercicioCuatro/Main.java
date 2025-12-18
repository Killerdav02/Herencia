package com.metodos.ejercicioCuatro;

public class Main {
    public static void main(String[] args) {
        Perro perro = new Perro("Max", 3, "Golden");
        perro.mostrarInfo();
        perro.comer();
        perro.ladrar();
        
        System.out.println();
        Gato gato = new Gato("Michi", 2, "Naranja");
        gato.mostrarInfo();
        gato.maullar();
        
        System.out.println();
        Pajaro pajaro = new Pajaro("Tweety", 1, true);
        pajaro.mostrarInfo();
        pajaro.cantar();
        pajaro.volar();
    }
}
