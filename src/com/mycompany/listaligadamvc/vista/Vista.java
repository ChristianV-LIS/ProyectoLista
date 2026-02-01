package com.mycompany.listaligadamvc.vista;

import java.util.Scanner;

public class Vista {
    private final Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public int mostrarMenu() {
        System.out.println("\n--- GESTIÓN DE LISTA LIGADA (MVC) ---");
        System.out.println("1. Insertar al principio");
        System.out.println("2. Insertar al final");
        System.out.println("3. Insertar en posición n");
        System.out.println("4. Mostrar lista (Iterativo)");
        System.out.println("5. Mostrar lista (Recursivo)");
        System.out.println("6. Calcular tamaño de la lista");
        System.out.println("7. Eliminar del principio");
        System.out.println("8. Eliminar del final");
        System.out.println("9. Eliminar un elemento específico (por valor)");
        System.out.println("10. Eliminar en posición n");
        System.out.println("11. Salir");
        System.out.print("Seleccione una opción: ");
        return scanner.nextInt();
    }

    public int pedirDato() {
        System.out.print("Ingrese el número entero: ");
        return scanner.nextInt();
    }

    public int pedirPosicion() {
        System.out.print("Ingrese la posicion: ");
        return scanner.nextInt();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">> " + mensaje);
    }

    public void mostrarLista(String contenido) {
        System.out.println("\nESTADO DE LA LISTA:");
        System.out.println(contenido);
    }
}