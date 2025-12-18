package com.metodos.ejercicioDos;

public class Gerente extends Empleado {
    private double bono;
    private String departamento;
    
    public Gerente(String nombre, String id, double salarioBase, double bono, String departamento) {
        super(nombre, id, salarioBase);
        this.bono = bono;
        this.departamento = departamento;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Bono: $" + bono);
        System.out.println("Departamento: " + departamento);
    }
    
    public double calcularSalario() {
        return salarioBase + bono;
    }
    
    public void dirigirReunion() {
        System.out.println(nombre + " está dirigiendo una reunión");
    }
}
