package com.metodos.ejercicioUno;

public class Moto extends Vehiculo {
    private boolean tieneCasco;
    
    public Moto(String marca, String modelo, int año, boolean tieneCasco) {
        super(marca, modelo, año);
        this.tieneCasco = tieneCasco;
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tiene casco: " + (tieneCasco ? "Sí" : "No"));
        System.out.println("Tipo: Moto");
    }
    
    public void hacerCaballito() {
        System.out.println("¡Haciendo caballito!");
    }
}
