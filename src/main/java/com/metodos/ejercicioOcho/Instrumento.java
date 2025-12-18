package com.metodos.ejercicioOcho;

public class Instrumento {
    protected String nombre;
    protected String marca;
    protected String tipo;
    
    public Instrumento(String nombre, String marca, String tipo) {
        this.nombre = nombre;
        this.marca = marca;
        this.tipo = tipo;
    }
    
    public void tocar() {
        System.out.println("Tocando " + nombre);
    }
    
    public void afinar() {
        System.out.println("Afinando " + nombre);
    }
    
    public void mostrarInfo() {
        System.out.println("Instrumento: " + nombre);
        System.out.println("Marca: " + marca);
        System.out.println("Tipo: " + tipo);
    }
}
