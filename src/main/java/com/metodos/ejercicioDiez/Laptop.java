package com.metodos.ejercicioDiez;

public class Laptop extends Dispositivo {
    private int memoriaRAM;
    private int almacenamientoGB;
    private String procesador;
    
    public Laptop(String marca, String modelo, double precio, int bateriaMah, 
                 int memoriaRAM, int almacenamientoGB, String procesador) {
        super(marca, modelo, precio, bateriaMah);
        this.memoriaRAM = memoriaRAM;
        this.almacenamientoGB = almacenamientoGB;
        this.procesador = procesador;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Procesador: " + procesador);
        System.out.println("RAM: " + memoriaRAM + " GB");
        System.out.println("Almacenamiento: " + almacenamientoGB + " GB");
    }
    
    public void programar() {
        System.out.println("Programando con " + memoriaRAM + " GB RAM");
    }
    
    public void ejecutarSoftware(String nombreSoftware) {
        System.out.println("Ejecutando " + nombreSoftware);
    }
    
    public double calcularAutonomia() {
        return (bateriaMah / 1000.0) * 0.7;
    }
}
