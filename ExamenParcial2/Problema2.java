package Unidad2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema2 {

    public static void main(String[] args) throws IOException {
        String[] opciones = {
            "Productos",
            "Punto de Venta",
            "Inventario",
            "Ventas",
            "Salida"
        };
        
        int opcionSeleccionada = 0;
        
        do {
            MostrarMenu(opciones);
            
            opcionSeleccionada = leerOpcion(opciones.length);
            
            procesarOpcion(opcionSeleccionada);
            
        } while (opcionSeleccionada != 5);
    }

    public static void MostrarMenu(String opciones[]) {
        System.out.println("\n=======================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");

        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    public static int leerOpcion(int totalOpciones) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int opcion = 0;
        boolean valida = false;
        
        while (!valida) {
            System.out.print("Seleccione una opción (1-" + totalOpciones + "): ");
            String entrada = br.readLine();
            
            if (entrada == null || entrada.trim().isEmpty()) {
                System.out.println("Error: La opción no puede estar vacía. Intente de nuevo.");
                continue;
            }
            
            try {
                opcion = Integer.parseInt(entrada.trim());
                
                if (opcion < 1 || opcion > totalOpciones) {
                    System.out.println("Error: Opción fuera de rango. Debe estar entre 1 y " + totalOpciones + ".");
                } else {
                    valida = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un valor numérico válido.");
            }
        }
        
        return opcion;
    }

    public static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
}