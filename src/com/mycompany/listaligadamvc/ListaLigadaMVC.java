/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listaligadamvc;

import com.mycompany.listaligadamvc.controlador.Controlador;
import com.mycompany.listaligadamvc.modelo.ListaLigada;
import com.mycompany.listaligadamvc.vista.Vista;

/**
 *
 * @author jgomez
 */
public class ListaLigadaMVC {

    
    public static void main(String[] args) {
        // Instanciar Modelo y Vista
        ListaLigada modelo = new ListaLigada();
        Vista vista = new Vista();

        // Inyectarlos al Controlador
        Controlador controlador = new Controlador(modelo, vista);

        // Arrancar la aplicación
        controlador.iniciar();
    }
    
}
