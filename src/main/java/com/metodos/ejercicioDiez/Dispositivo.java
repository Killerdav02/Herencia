package com.metodos.ejercicioDiez;

public class Dispositivo {
    protected String marca;
    protected String modelo;
    protected double precio;
    protected int bateriaMah;
    
    public Dispositivo(String marca, String modelo, double precio, int bateriaMah) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.bateriaMah = bateriaMah;
    }
    
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Precio: $" + precio);
        System.out.println("Batería: " + bateriaMah + " mAh");
    }
    
    public void encender() {
        System.out.println(modelo + " encendido");
    }
    
    public void apagar() {
        System.out.println(modelo + " apagado");
    }
    
    public double calcularAutonomia() {
        return bateriaMah / 1000.0;
    }
}
