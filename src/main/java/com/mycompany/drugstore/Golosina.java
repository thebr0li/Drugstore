package com.mycompany.drugstore;

public class Golosina extends Producto{
    
    private boolean aptoCeliacos;

    public Golosina(int id, String nombre, int precioBase, int stock, boolean aptoCeliacos) {
        super(id, nombre, precioBase, stock);
        this.aptoCeliacos = aptoCeliacos;
    }
    
    @Override
    public void mostrarDetalles(){
        String tacc = aptoCeliacos ? "Sin TACC" : "Contiene  TACC";
        System.out.println("Golosina: " + getNombre() + " - " + tacc + " - | Precio: " + getPrecioBase());
    }
}
