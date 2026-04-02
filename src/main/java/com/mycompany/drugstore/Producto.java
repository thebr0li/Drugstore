package com.mycompany.drugstore;

public abstract class Producto {
    private int id;
    private String nombre;
    private int precioBase;
    private int stock;

    public Producto(int id, String nombre, int precioBase, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public int getStock() {
        return stock;
    }
    
    public int getId() {
        return id;
    }
    
    public void controlStock(int cantidad){
        if(cantidad <= this.stock){
            this.stock -= cantidad;
        }else{
            System.out.println("No hay stock de: " + nombre);
        }
    }
    
    public abstract void mostrarDetalles();
    
}
