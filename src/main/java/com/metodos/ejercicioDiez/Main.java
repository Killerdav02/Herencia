package com.metodos.ejercicioDiez;

public class Main {
    public static void main(String[] args) {
        Smartphone smartphone = new Smartphone("Samsung", "Galaxy S23", 999.99, 4500,
                "Android", 108, true);
        smartphone.mostrarInfo();
        smartphone.encender();
        smartphone.hacerLlamada("+1234567890");

        System.out.println();
        Tablet tablet = new Tablet("Apple", "iPad Pro", 1199.99, 7500, 12.9, true);
        tablet.mostrarInfo();
        tablet.dibujar();

        System.out.println();
        Laptop laptop = new Laptop("Dell", "XPS 15", 1899.99, 6500, 32, 1000, "Intel i7");
        laptop.mostrarInfo();
        laptop.programar();
    }
}
