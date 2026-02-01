package com.mycompany.listaligadamvc.controlador;

import com.mycompany.listaligadamvc.modelo.ListaLigada;
import com.mycompany.listaligadamvc.vista.Vista;

public class Controlador {
    private final ListaLigada modelo;
    private final Vista vista;

    public Controlador(ListaLigada modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        boolean continuar = true;
        String listaStr;

        while (continuar) {
            int opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1: // Insertar al principio
                    int d1 = vista.pedirDato();
                    modelo.insertarInicio(d1);
                    vista.mostrarMensaje("Dato insertado al inicio.");
                    vista.mostrarLista(modelo.obtenerListaString());
                    break;

                case 2: // Insertar al final
                    int d2 = vista.pedirDato();
                    modelo.insertarFinal(d2);
                    vista.mostrarMensaje("Dato insertado al final.");
                    vista.mostrarLista(modelo.obtenerListaString());
                    break;

                case 3: // Insertar en posición n
                    int d3 = vista.pedirDato();
                    int posInsertar = vista.pedirPosicion();
                    if (modelo.insertarEnPosicion(d3, posInsertar)) {
                        vista.mostrarMensaje("Dato insertado en la posición " + posInsertar + ".");
                        vista.mostrarLista(modelo.obtenerListaString());
                    } else {
                        vista.mostrarMensaje("Error: Posición inválida.");
                    }
                    break;

                case 4: // Mostrar lista (Iterativo)
                    listaStr = modelo.obtenerListaString();
                    vista.mostrarLista(listaStr);
                    break;

                case 5: // Mostrar lista (Recursivo)
                    listaStr = modelo.obtenerListaRecursiva();
                    vista.mostrarLista(listaStr);
                    break;

                case 6: // Calcular tamaño
                    int tamaño = modelo.calcularTamaño();
                    vista.mostrarMensaje("El tamaño de la lista es " + tamaño + ".");
                    break;

                case 7: // Eliminar del principio
                    if (modelo.eliminarInicio()) {
                        vista.mostrarMensaje("Elemento inicial eliminado.");
                        vista.mostrarLista(modelo.obtenerListaString());
                    } else {
                        vista.mostrarMensaje("Error: La lista está vacía.");
                    }
                    break;

                case 8: // Eliminar del final
                    if (modelo.eliminarFinal()) {
                        vista.mostrarMensaje("Elemento final eliminado.");
                        vista.mostrarLista(modelo.obtenerListaString());
                    } else {
                        vista.mostrarMensaje("Error: La lista está vacía.");
                    }
                    break;

                case 9: // Eliminar un elemento específico (por valor)
                    int d4 = vista.pedirDato();
                    if (modelo.eliminarDato(d4)) {
                        vista.mostrarMensaje("Elemento " + d4 + " eliminado.");
                        vista.mostrarLista(modelo.obtenerListaString());
                    } else {
                        vista.mostrarMensaje("Error: El elemento no existe o la lista está vacía.");
                    }
                    break;

                case 10: // Eliminar en posición n
                    int posEliminar = vista.pedirPosicion();
                    if (modelo.eliminarEnPosicion(posEliminar)) {
                        vista.mostrarMensaje("Elemento eliminado en la posición " + posEliminar + ".");
                        vista.mostrarLista(modelo.obtenerListaString());
                    } else {
                        vista.mostrarMensaje("Error: Posición inválida o lista vacía.");
                    }
                    break;

                case 11: // Salir
                    continuar = false;
                    vista.mostrarMensaje("Saliendo del sistema.");
                    break;

                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
        }
    }
}