package com.metodos.ejercicioSiete;

public class Main {
    public static void main(String[] args) {
        CuentaAhorro ahorro = new CuentaAhorro("AH-001", "Laura Martinez", 5000, 3.5);
        ahorro.mostrarInfo();
        ahorro.depositar(1000);
        ahorro.retirar(500);
        ahorro.aplicarInteres();
        System.out.println("Saldo: $" + ahorro.getSaldo());
        
        System.out.println();
        CuentaCorriente corriente = new CuentaCorriente("CC-001", "Pedro Sanchez", 2000, 1000, 15);
        corriente.mostrarInfo();
        corriente.retirar(2800);
        corriente.cobrarComision();
        System.out.println("Saldo: $" + corriente.getSaldo());
    }
}
