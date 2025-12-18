package com.metodos.ejercicioSiete;

public class CuentaBancaria {
    protected String numeroCuenta;
    protected String titular;
    protected double saldo;
    
    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    
    public void mostrarInfo() {
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + String.format("%.2f", saldo));
    }
    
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito: $" + monto);
        }
    }
    
    public boolean retirar(double monto) {
        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro: $" + monto);
            return true;
        }
        System.out.println("Fondos insuficientes");
        return false;
    }
    
    public double getSaldo() {
        return saldo;
    }
}
