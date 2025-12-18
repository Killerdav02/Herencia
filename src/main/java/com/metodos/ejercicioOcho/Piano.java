package com.metodos.ejercicioOcho;

public class Piano extends Instrumento {
    private int numeroTeclas;
    private boolean esCola;
    
    public Piano(String marca, int numeroTeclas, boolean esCola) {
        super("Piano", marca, esCola ? "De Cola" : "Vertical");
        this.numeroTeclas = numeroTeclas;
        this.esCola = esCola;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Teclas: " + numeroTeclas);
    }
    
    public void tocar() {
        System.out.println("Tocando melodias en piano " + tipo);
    }
    
    public void afinar() {
        System.out.println("Afinando " + numeroTeclas + " teclas");
    }
    
    public void tocarArpeggio() {
        System.out.println("Ejecutando arpegio");
    }
}
