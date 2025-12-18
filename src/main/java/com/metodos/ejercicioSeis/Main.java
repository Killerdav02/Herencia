package com.metodos.ejercicioSeis;

public class Main {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Maria", "Gonzalez", "12345678A", 20, 
                                               "EST001", "Ingenieria", 9.0);
        estudiante.mostrarInfo();
        estudiante.estudiar();
        System.out.println("Becado: " + (estudiante.esBecado() ? "Si" : "No"));
        
        System.out.println();
        String[] materias = {"Programacion", "Algoritmos", "BD"};
        Profesor profesor = new Profesor("Juan", "Perez", "87654321B", 45, 
                                        "PROF001", "Computacion", materias);
        profesor.mostrarInfo();
        profesor.impartirClase("Programacion");
    }
}
