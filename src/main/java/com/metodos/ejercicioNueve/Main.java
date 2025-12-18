package com.metodos.ejercicioNueve;

public class Main {
    public static void main(String[] args) {
        Terrestre autobus = new Terrestre("Autobus", 50, 80, 6, "Diesel");
        autobus.mostrarInfo();
        autobus.mover();
        autobus.acelerar();
        
        System.out.println();
        Aereo avion = new Aereo("Boeing 747", 400, 900, 13000, "Turbofan");
        avion.mostrarInfo();
        avion.despegar();
        avion.mover();
        
        System.out.println();
        Maritimo barco = new Maritimo("Crucero", 3000, 45, 300, "Helice");
        barco.mostrarInfo();
        barco.zarpar();
        barco.mover();
    }
}
