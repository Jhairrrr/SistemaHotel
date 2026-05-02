/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class Familiar extends Habitacion {
    private int maxPersonas;
    private int numCamas;
    private boolean tieneCocina;

    public Familiar() {
    }

    public Familiar(int maxPersonas, int numCamas, boolean tieneCocina) {
        this.maxPersonas = maxPersonas;
        this.numCamas = numCamas;
        this.tieneCocina = tieneCocina;
    }

    public Familiar(int maxPersonas, int numCamas, boolean tieneCocina, int nHabitacion, String tipo, double pagoNoche, String estado) {
        super(nHabitacion, tipo, pagoNoche, estado);
        this.maxPersonas = maxPersonas;
        this.numCamas = numCamas;
        this.tieneCocina = tieneCocina;
    }

    public int getMaxPersonas() {
        return maxPersonas;
    }

    public void setMaxPersonas(int maxPersonas) {
        this.maxPersonas = maxPersonas;
    }

    public int getNumCamas() {
        return numCamas;
    }

    public void setNumCamas(int numCamas) {
        this.numCamas = numCamas;
    }

    public boolean isTieneCocina() {
        return tieneCocina;
    }

    public void setTieneCocina(boolean tieneCocina) {
        this.tieneCocina = tieneCocina;
    }

    @Override
    public String toString() {
        super.leerHabitacion();
        return "Familiar{" + "maxPersonas=" + maxPersonas + ", numCamas=" + numCamas + ", tieneCocina=" + tieneCocina + '}';
    } 
}
