package com.mycompany.gestiontienda; 
import java.util.HashMap;
import java.util.Map;

public class GestionTienda {

    public static void main(String[] args) {
        //Creación de la colección (Diccionario)
        HashMap<String, Double> productos = new HashMap<>();

        //Agregar datos
        productos.put("Manzanas", 0.50);
        productos.put("Pan", 0.25);
        productos.put("Leche", 0.95);
        productos.put("Huevos", 0.15);

        System.out.println("--- Inventario de la Tienda ---");

        //Mostrar la información y recorrer
        for (Map.Entry<String, Double> entrada : productos.entrySet()) {
            System.out.println("Articulo: " + entrada.getKey() + " - Precio: $" + entrada.getValue());
        }

        //Operación básica: Buscar
        String buscar = "Leche";
        if (productos.containsKey(buscar)) {
            System.out.println("\nBusqueda: La " + buscar + " cuesta $" + productos.get(buscar));
        }

        //Operación básica: Eliminar
        productos.remove("Huevos");
        System.out.println("\nSe han agotado los huevos.");
        
        System.out.println("Total de productos distintos: " + productos.size());
    }
}