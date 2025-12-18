package com.metodos.ejercicioCinco;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Electronico laptop = new Electronico("Laptop Dell", 1200.0, "E001", 24, "Dell");
        laptop.mostrarInfo();
        System.out.println("Precio final: $" + laptop.calcularPrecioFinal());
        
        System.out.println();
        Alimento leche = new Alimento("Leche", 2.5, "A001", 
                                      LocalDate.now().plusDays(7), true);
        leche.mostrarInfo();
        System.out.println("Precio final: $" + leche.calcularPrecioFinal());
    }
}
