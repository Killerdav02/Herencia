package com.metodos.ejercicioSeis;

public class Persona {
    protected String nombre;
    protected String apellido;
    protected String dni;
    protected int edad;
    
    public Persona(String nombre, String apellido, String dni, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.edad = edad;
    }
    
    public void mostrarInfo() {
        System.out.println("Nombre completo: " + nombre + " " + apellido);
        System.out.println("DNI: " + dni);
        System.out.println("Edad: " + edad + " años");
    }
    
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}
