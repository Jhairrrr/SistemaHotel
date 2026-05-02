/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class NodoHabitacionReservada {

    HabitacionReservada habitacionReservada;
    NodoHabitacionReservada sgte;

    public NodoHabitacionReservada() {
         this.habitacionReservada = null;
        this.sgte = null;
    }
    
    public NodoHabitacionReservada(HabitacionReservada habitacionReservada) {
        this.habitacionReservada = habitacionReservada;
        this.sgte = null;
    }

    public HabitacionReservada getHabitacionReservada() {
        return habitacionReservada;
    }

    public void setHabitacionReservada(HabitacionReservada habitacionReservada) {
        this.habitacionReservada = habitacionReservada;
    }

    public NodoHabitacionReservada getSgte() {
        return sgte;
    }

    public void setSgte(NodoHabitacionReservada sgte) {
        this.sgte = sgte;
    }

}
