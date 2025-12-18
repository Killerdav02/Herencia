package com.metodos.ejercicioSeis;

public class Estudiante extends Persona {
    private String matricula;
    private String carrera;
    private double promedio;

    public Estudiante(String nombre, String apellido, String dni, int edad,
            String matricula, String carrera, double promedio) {
        super(nombre, apellido, dni, edad);
        this.matricula = matricula;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Matricula: " + matricula);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }

    public void estudiar() {
        System.out.println(getNombreCompleto() + " estudiando " + carrera);
    }

    public boolean esBecado() {
        return promedio >= 8.5;
    }
}
