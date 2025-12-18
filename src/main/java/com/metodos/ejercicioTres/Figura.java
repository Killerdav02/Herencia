package com.metodos.ejercicioTres;

public class Figura {
    protected String color;
    
    public Figura(String color) {
        this.color = color;
    }
    
    public double calcularArea() {
        return 0;
    }
    
    public double calcularPerimetro() {
        return 0;
    }
    
    public void mostrarInfo() {
        System.out.println("Color: " + color);
    }
}
