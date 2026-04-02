package com.mycompany.drugstore;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Drugstore {

    public static void main(String[] args) {
        List<Producto> almacen = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        Producto cocaCola = new Bebida(1, "Coca Cola", 1600, 24, false, 1500);
        Producto AO = new Bebida(2, "Andes Origen IPA", 2600, 16, true, 1000);
        Producto alfajor = new Golosina(3, "Terrabusi negro", 1200, 30, false);
        Producto gomitas = new Golosina(4, "Gomitas mogul", 600, 10, true);
        
        almacen.add(cocaCola);
        almacen.add(AO);
        almacen.add(alfajor);
        almacen.add(gomitas);
        
        System.out.println("-- Lista Productos--");
        
        for (Producto p : almacen){
            p.mostrarDetalles();
        }
        
        int opcion, compra;
        boolean prodEncontrado = false;
        do{
            System.out.println("1.Ver catalogo\n2.Comprar\n3.Salir");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 1:
                    for(Producto p : almacen){
                        System.out.println("ID (" + p.getId() + ")");
                        p.mostrarDetalles();
                    }
                    break;
                case 2:
                    System.out.println("Ingresa el ID del producto a comprar");
                    compra = sc.nextInt();
                    
                    for(Producto p : almacen){
                        if(p.getId() == compra){
                            prodEncontrado = true;
                            if(p.getStock() > 0){
                                p.controlStock(1);
                                System.out.println("Se compro " + p.getNombre());
                                System.out.println("Stock restante" + p.getStock());
                            }else{
                                System.out.println("No queda stock de " + p.getNombre());
                            }
                            break;
                        }
                    }
                    if(!prodEncontrado){
                        System.out.println("Ingrese un ID valido");
                    }
                    break;
                case 3:
                    System.out.println("Gracias, vuelva pronto :)");
                    break;
                default:
                    System.out.println("Opcion invalida, por favor intente de nuevo");
                    break;
            }
        }while (opcion != 3);
        
        sc.close();
        
    }
}
