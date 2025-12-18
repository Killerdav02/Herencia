package com.metodos.ejercicioCinco;

public class Electronico extends Producto {
    private int garantiaMeses;
    private String marca;
    
    public Electronico(String nombre, double precio, String codigo, int garantiaMeses, String marca) {
        super(nombre, precio, codigo);
        this.garantiaMeses = garantiaMeses;
        this.marca = marca;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Marca: " + marca);
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
    
    public double calcularPrecioFinal() {
        return precio * 1.16;
    }
    
    public void extenderGarantia(int mesesExtra) {
        this.garantiaMeses += mesesExtra;
        System.out.println("Garantía extendida a " + garantiaMeses + " meses");
    }
}
