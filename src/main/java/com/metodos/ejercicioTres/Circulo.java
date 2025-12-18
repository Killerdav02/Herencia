package com.metodos.ejercicioTres;

public class Circulo extends Figura {
    private double radio;
    
    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }
    
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
    
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
    
    public void mostrarInfo() {
        System.out.println("Circulo");
        super.mostrarInfo();
        System.out.println("Radio: " + radio);
        System.out.println("Area: " + calcularArea());
    }
}
