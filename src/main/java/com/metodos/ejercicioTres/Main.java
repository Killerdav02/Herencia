package com.metodos.ejercicioTres;


public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo("Rojo", 5.0);
        circulo.mostrarInfo();
        
        System.out.println();
        Rectangulo rectangulo = new Rectangulo("Azul", 4.0, 6.0);
        rectangulo.mostrarInfo();
        
        System.out.println();
        Triangulo triangulo = new Triangulo("Verde", 6.0, 4.0, 5.0, 5.0);
        triangulo.mostrarInfo();
    }
}
