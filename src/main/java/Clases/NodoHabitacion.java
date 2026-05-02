/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class NodoHabitacion {
    private NodoHabitacion sgte;
    private NodoHabitacion ant;
    private Habitacion info;

    public NodoHabitacion() {
    }

    public NodoHabitacion(Habitacion info) {
        this.info = info;
        this.sgte = null;
        this.ant = null;
    }

    public NodoHabitacion(NodoHabitacion sgte, NodoHabitacion ant, Habitacion info) {
        this.sgte = sgte;
        this.ant = ant;
        this.info = info;
    }

    public NodoHabitacion getSgte() {
        return sgte;
    }

    public void setSgte(NodoHabitacion sgte) {
        this.sgte = sgte;
    }

    public NodoHabitacion getAnt() {
        return ant;
    }

    public void setAnt(NodoHabitacion ant) {
        this.ant = ant;
    }

    public Habitacion getInfo() {
        return info;
    }

    public void setInfo(Habitacion info) {
        this.info = info;
    }
    
    
}
