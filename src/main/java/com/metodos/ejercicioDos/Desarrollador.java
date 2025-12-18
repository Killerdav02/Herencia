package com.metodos.ejercicioDos;

public class Desarrollador extends Empleado {
    private String lenguajePrincipal;
    private int proyectosCompletados;
    
    public Desarrollador(String nombre, String id, double salarioBase, String lenguajePrincipal, int proyectosCompletados) {
        super(nombre, id, salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
        this.proyectosCompletados = proyectosCompletados;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Lenguaje: " + lenguajePrincipal);
        System.out.println("Proyectos: " + proyectosCompletados);
    }
    
    public void programar() {
        System.out.println(nombre + " programando en " + lenguajePrincipal);
    }
    
    public double calcularSalario() {
        return salarioBase + (proyectosCompletados * 100);
    }
}
