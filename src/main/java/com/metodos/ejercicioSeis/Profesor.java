package com.metodos.ejercicioSeis;

public class Profesor extends Persona {
    private String codigoProfesor;
    private String departamento;
    private String[] materiasImpartidas;

    public Profesor(String nombre, String apellido, String dni, int edad,
            String codigoProfesor, String departamento, String[] materiasImpartidas) {
        super(nombre, apellido, dni, edad);
        this.codigoProfesor = codigoProfesor;
        this.departamento = departamento;
        this.materiasImpartidas = materiasImpartidas;
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Codigo: " + codigoProfesor);
        System.out.println("Departamento: " + departamento);
        System.out.print("Materias: ");
        for (int i = 0; i < materiasImpartidas.length; i++) {
            System.out.print(materiasImpartidas[i]);
            if (i < materiasImpartidas.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public void impartirClase(String materia) {
        System.out.println(getNombreCompleto() + " impartiendo " + materia);
    }

    public void calificar() {
        System.out.println(getNombreCompleto() + " calificando");
    }
}
