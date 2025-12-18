package com.metodos.ejercicioTres;

public class Triangulo extends Figura {
    private double base;
    private double altura;
    private double lado1;
    private double lado2;
    
    public Triangulo(String color, double base, double altura, double lado1, double lado2) {
        super(color);
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }
    
    public double calcularArea() {
        return (base * altura) / 2;
    }
    
    public double calcularPerimetro() {
        return base + lado1 + lado2;
    }
    
    public void mostrarInfo() {
        System.out.println("Triangulo");
        super.mostrarInfo();
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Area: " + calcularArea());
    }
}
