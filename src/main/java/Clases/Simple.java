/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class Simple extends Habitacion {
    private boolean tieneTV;
    private boolean numVentilador;
    private String tamanioCama;

    public Simple() {
    }

    public Simple(boolean tieneTV, boolean numVentilador, String tamanioCama) {
        this.tieneTV = tieneTV;
        this.numVentilador = numVentilador;
        this.tamanioCama = tamanioCama;
    }

    public Simple(boolean tieneTV, boolean numVentilador, String tamanioCama, int nHabitacion, String tipo, double pagoNoche, String estado) {
        super(nHabitacion, tipo, pagoNoche, estado);
        this.tieneTV = tieneTV;
        this.numVentilador = numVentilador;
        this.tamanioCama = tamanioCama;
    }

    public boolean isTieneTV() {
        return tieneTV;
    }

    public void setTieneTV(boolean tieneTV) {
        this.tieneTV = tieneTV;
    }

    public boolean isNumVentilador() {
        return numVentilador;
    }

    public void setNumVentilador(boolean numVentilador) {
        this.numVentilador = numVentilador;
    }

    public String getTamanioCama() {
        return tamanioCama;
    }

    public void setTamanioCama(String tamanioCama) {
        this.tamanioCama = tamanioCama;
    }

    @Override
    public String toString() {
        super.leerHabitacion();
        return "Simple{" + "tieneTV=" + tieneTV + ", numVentilador=" + numVentilador + ", tamanioCama=" + tamanioCama + '}';
    } 
    
}
