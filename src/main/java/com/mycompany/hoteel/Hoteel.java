/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hoteel;

import GUIS.Login;
import Clases.Hotel;

/**
 *
 * @author frank
 */
public class Hoteel {
    public static final String archivoTrabajadores = "trabajadores.dat";
    public static final String archivoClientes = "clientes.dat";
    public static final String archivoHabitaciones = "habitaciones.dat";
    public static final String archivoReservas = "reservas.dat";
    public static final String archivoAlojamientos = "alojamientos.dat";   
 
    public static void main(String[] args) {
        // Inicializar el sistema del hotel
        Hotel.getInstance();
        
        // Mostrar ventana de login
        Login log = new Login();
        log.setVisible(true);
    }
}
