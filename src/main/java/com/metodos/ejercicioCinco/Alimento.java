package com.metodos.ejercicioCinco;

import java.time.LocalDate;

public class Alimento extends Producto {
    private LocalDate fechaCaducidad;
    private boolean refrigeracion;
    
    public Alimento(String nombre, double precio, String codigo, LocalDate fechaCaducidad, boolean refrigeracion) {
        super(nombre, precio, codigo);
        this.fechaCaducidad = fechaCaducidad;
        this.refrigeracion = refrigeracion;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Caducidad: " + fechaCaducidad);
        System.out.println("Refrigeracion: " + (refrigeracion ? "Si" : "No"));
    }
    
    public double calcularPrecioFinal() {
        return precio * 1.05;
    }
    
    public boolean estaCaducado() {
        return LocalDate.now().isAfter(fechaCaducidad);
    }
}
