package com.mycompany.listaligadamvc.modelo;

public class ListaLigada {
    private Nodo inicio;

    public ListaLigada() {
        this.inicio = null;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    // --- Insertar al principio ---
    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (!estaVacia()) {
            nuevo.setSiguiente(inicio);
        }
        inicio = nuevo;
    }

    public boolean insertarEnPosicion(int dato, int pos) {
        if (pos < 0) return false;

        if (pos == 0) {
            insertarInicio(dato);
            return true;
        }

        Nodo nuevo = new Nodo(dato);
        Nodo auxiliar = inicio;
        int contador = 0;

        // Recorremos hasta encontrar la posición anterior (pos - 1)
        while (auxiliar != null && contador < pos - 1) {
            auxiliar = auxiliar.getSiguiente();
            contador++;
        }

        // Si auxiliar es null, la posición está fuera de rango
        if (auxiliar == null) return false;

        nuevo.setSiguiente(auxiliar.getSiguiente());
        auxiliar.setSiguiente(nuevo);
        return true;
    }

    // --- Insertar al final ---
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            inicio = nuevo;
        } else {
            Nodo auxiliar = inicio;
            while (auxiliar.getSiguiente() != null) {
                auxiliar = auxiliar.getSiguiente();
            }
            auxiliar.setSiguiente(nuevo);
        }
    }

    // --- Eliminar del principio ---
    public boolean eliminarInicio() {
        if (estaVacia()) return false;
        
        inicio = inicio.getSiguiente();
        return true;
    }

    // --- Eliminar del final ---
    public boolean eliminarFinal() {
        if (estaVacia()) return false;

        if (inicio.getSiguiente() == null) {
            inicio = null; // Solo había un elemento
        } else {
            Nodo auxiliar = inicio;
            // Avanzar hasta el penúltimo
            while (auxiliar.getSiguiente().getSiguiente() != null) {
                auxiliar = auxiliar.getSiguiente();
            }
            auxiliar.setSiguiente(null);
        }
        return true;
    }

    // --- Eliminar un elemento específico (primera ocurrencia) ---
    public boolean eliminarDato(int dato) {
        if (estaVacia()) return false;

        if (inicio.getDato() == dato) {
            inicio = inicio.getSiguiente();
            return true;
        }

        Nodo anterior = inicio;
        Nodo auxiliar = inicio.getSiguiente();

        while (auxiliar != null) {
            if (auxiliar.getDato() == dato) {
                anterior.setSiguiente(auxiliar.getSiguiente());
                return true;
            }
            anterior = auxiliar;
            auxiliar = auxiliar.getSiguiente();
        }
        return false; // No se encontró
    }

    public boolean eliminarEnPosicion(int pos) {
        if (estaVacia() || pos < 0)
            return false;

        if (pos == 0)
            return eliminarInicio();

        Nodo anterior = inicio;
        int contador = 0;

        // Buscar el nodo previo al que queremos eliminar
        while (anterior.getSiguiente() != null && contador < pos - 1) {
            anterior = anterior.getSiguiente();
            contador++;
        }

        // Verificamos si existe el nodo a eliminar
        if (anterior.getSiguiente() == null)
            return false;

        // Saltamos el nodo a eliminar
        Nodo eliminar = anterior.getSiguiente();
        anterior.setSiguiente(eliminar.getSiguiente());

        return true;
    }

    public String obtenerListaRecursiva() {
        if (estaVacia())
            return "La lista está vacía (Recursivo).";
        return "[Inicio] -> " + recorrerRecursivoAux(inicio);
    }

    private String recorrerRecursivoAux(Nodo nodo) {
        if (nodo == null)
            return "null";
        return nodo.getDato() + " -> " + recorrerRecursivoAux(nodo.getSiguiente());
    }

    public int calcularTamaño() {
        int contador = 0;
        Nodo auxiliar = inicio;
        while (auxiliar != null) {
            contador++;
            auxiliar = auxiliar.getSiguiente();
        }
        return contador;
    }

    // --- Recorrer (Devuelve String para que la vista lo imprima) ---
    public String obtenerListaString() {
        if (estaVacia()) return "La lista está vacía.";
        
        StringBuilder sb = new StringBuilder();
        Nodo auxiliar = inicio;
        sb.append("[Inicio] -> ");
        while (auxiliar != null) {
            sb.append(auxiliar.getDato()).append(" -> ");
            auxiliar = auxiliar.getSiguiente();
        }
        sb.append("null");
        return sb.toString();
    }
}