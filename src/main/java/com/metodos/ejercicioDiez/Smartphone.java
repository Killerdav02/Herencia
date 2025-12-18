package com.metodos.ejercicioDiez;

public class Smartphone extends Dispositivo {
    private String sistemaOperativo;
    private int camaraMegapixeles;
    private boolean es5G;
    
    public Smartphone(String marca, String modelo, double precio, int bateriaMah, 
                     String sistemaOperativo, int camaraMegapixeles, boolean es5G) {
        super(marca, modelo, precio, bateriaMah);
        this.sistemaOperativo = sistemaOperativo;
        this.camaraMegapixeles = camaraMegapixeles;
        this.es5G = es5G;
    }
    
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("SO: " + sistemaOperativo);
        System.out.println("Camara: " + camaraMegapixeles + " MP");
        System.out.println("5G: " + (es5G ? "Si" : "No"));
    }
    
    public void hacerLlamada(String numero) {
        System.out.println("Llamando a " + numero);
    }
    
    public void tomarFoto() {
        System.out.println("Tomando foto " + camaraMegapixeles + " MP");
    }
}
