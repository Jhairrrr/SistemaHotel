/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class Suite extends Habitacion {
    private boolean tieneJacuzzi;
    private int numTelevisor;
    private boolean tieneMinibar;

    public Suite() {
    }

    public Suite(boolean tieneJacuzzi, int numTelevisor, boolean tieneMinibar) {
        this.tieneJacuzzi = tieneJacuzzi;
        this.numTelevisor = numTelevisor;
        this.tieneMinibar = tieneMinibar;
    }

    public Suite(boolean tieneJacuzzi, int numTelevisor, boolean tieneMinibar, int nHabitacion, String tipo, double pagoNoche, String estado) {
        super(nHabitacion, tipo, pagoNoche, estado);
        this.tieneJacuzzi = tieneJacuzzi;
        this.numTelevisor = numTelevisor;
        this.tieneMinibar = tieneMinibar;
    }

    public boolean isTieneJacuzzi() {
        return tieneJacuzzi;
    }

    public void setTieneJacuzzi(boolean tieneJacuzzi) {
        this.tieneJacuzzi = tieneJacuzzi;
    }

    public int getNumTelevisor() {
        return numTelevisor;
    }

    public void setNumTelevisor(int numTelevisor) {
        this.numTelevisor = numTelevisor;
    }

    public boolean isTieneMinibar() {
        return tieneMinibar;
    }

    public void setTieneMinibar(boolean tieneMinibar) {
        this.tieneMinibar = tieneMinibar;
    }

    @Override
    public String toString() {
        super.leerHabitacion();
        return "Suite{" + "tieneJacuzzi=" + tieneJacuzzi + ", numTelevisor=" + numTelevisor + ", tieneMinibar=" + tieneMinibar + '}';
    }
    
    
}
