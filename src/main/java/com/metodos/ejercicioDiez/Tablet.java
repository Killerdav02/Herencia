package com.metodos.ejercicioDiez;

public class Tablet extends Dispositivo {
    private double tamanoPantalla;
    private boolean tieneLapiz;
    
    public Tablet(String marca, String modelo, double precio, int bateriaMah, 
                 double tamanoPantalla, boolean tieneLapiz) {
        super(marca, modelo, precio, bateriaMah);
        this.tamanoPantalla = tamanoPantalla;
        this.tieneLapiz = tieneLapiz;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Pantalla: " + tamanoPantalla + " pulgadas");
        System.out.println("Lapiz: " + (tieneLapiz ? "Si" : "No"));
    }
    
    public void dibujar() {
        if (tieneLapiz) {
            System.out.println("Dibujando con lapiz");
        } else {
            System.out.println("No tiene lapiz");
        }
    }
    
    public void leerLibro() {
        System.out.println("Leyendo libro");
    }
}
