package com.metodos.ejercicioSiete;

public class CuentaCorriente extends CuentaBancaria {
    private double limiteDescubierto;
    private double comisionMantenimiento;
    
    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial, 
                          double limiteDescubierto, double comisionMantenimiento) {
        super(numeroCuenta, titular, saldoInicial);
        this.limiteDescubierto = limiteDescubierto;
        this.comisionMantenimiento = comisionMantenimiento;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Descubierto: $" + limiteDescubierto);
        System.out.println("Comision: $" + comisionMantenimiento);
    }
    
    public boolean retirar(double monto) {
        if (monto > 0 && (saldo + limiteDescubierto) >= monto) {
            saldo -= monto;
            System.out.println("Retiro: $" + monto);
            if (saldo < 0) {
                System.out.println("Cuenta en descubierto");
            }
            return true;
        }
        System.out.println("Limite excedido");
        return false;
    }
    
    public void cobrarComision() {
        saldo -= comisionMantenimiento;
        System.out.println("Comision cobrada: $" + comisionMantenimiento);
    }
}
