package com.metodos.ejercicioCinco;

public class Producto {
    protected String nombre;
    protected double precio;
    protected String codigo;
    
    public Producto(String nombre, double precio, String codigo) {
        this.nombre = nombre;
        this.precio = precio;
        this.codigo = codigo;
    }
    
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Código: " + codigo);
    }
    
    public double calcularPrecioFinal() {
        return precio;
    }
}
