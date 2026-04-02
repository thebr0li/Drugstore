package com.mycompany.drugstore;

public class Bebida extends Producto {
    
    private boolean contieneAlcohol;
    private int ml;

    public Bebida(int id, String nombre, int precioBase, int stock, boolean contieneAlcohol, int ml) {
        super(id, nombre, precioBase, stock);
        this.contieneAlcohol = contieneAlcohol;
        this.ml = ml;
    }
    
    @Override
    public void mostrarDetalles(){
        String tipo = contieneAlcohol ? "+18" : "Sin alcohol";
        System.out.println("Bebida: " + getNombre() + " (" + ml + "ml) - " + tipo + " - | Precio: " + getPrecioBase());
    }
}
