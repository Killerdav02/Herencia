package com.metodos.ejercicioDos;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Lopez", "G001", 3000, 1500, "Ventas");
        gerente.mostrarInfo();
        System.out.println("Salario: $" + gerente.calcularSalario());
        gerente.dirigirReunion();
        
        System.out.println();
        Desarrollador dev = new Desarrollador("Ana Garcia", "D001", 2500, "Java", 15);
        dev.mostrarInfo();
        System.out.println("Salario: $" + dev.calcularSalario());
        dev.programar();
    }
}
