package com.metodos.ejercicioSiete;

public class CuentaAhorro extends CuentaBancaria {
    private double tasaInteres;
    private int limitesRetiroMensual;
    private int retirosRealizados;
    
    public CuentaAhorro(String numeroCuenta, String titular, double saldoInicial, double tasaInteres) {
        super(numeroCuenta, titular, saldoInicial);
        this.tasaInteres = tasaInteres;
        this.limitesRetiroMensual = 5;
        this.retirosRealizados = 0;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Interes: " + tasaInteres + "%");
        System.out.println("Retiros: " + retirosRealizados + "/" + limitesRetiroMensual);
    }
    
    public boolean retirar(double monto) {
        if (retirosRealizados >= limitesRetiroMensual) {
            System.out.println("Limite de retiros alcanzado");
            return false;
        }
        boolean exito = super.retirar(monto);
        if (exito) {
            retirosRealizados++;
        }
        return exito;
    }
    
    public void aplicarInteres() {
        double interes = saldo * (tasaInteres / 100);
        saldo += interes;
        System.out.println("Interes aplicado: $" + interes);
    }
}
