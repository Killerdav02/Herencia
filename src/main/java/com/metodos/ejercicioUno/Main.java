package com.metodos.ejercicioUno;

public class Main {
    public static void main(String[] args) {
        Auto auto = new Auto("Toyota", "Corolla", 2023, 4);
        auto.mostrarInfo();
        auto.encender();
        auto.abrirMaletero();
        
        System.out.println();
        Moto moto = new Moto("Honda", "CBR", 2022, true);
        moto.mostrarInfo();
        moto.encender();
    }
}
