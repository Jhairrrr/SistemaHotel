/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class HabitacionReservada {

        private Habitacion habitacion;
        private int noches;

        public HabitacionReservada(Habitacion habitacion, int noches) {
            this.habitacion = habitacion;
            this.noches = noches;
        }

        public HabitacionReservada() {
        }

        public Habitacion getHabitacion() {
            return habitacion;
        }

        public void setHabitacion(Habitacion habitacion) {
            this.habitacion = habitacion;
        }

        public int getNoches() {
            return noches;
        }

        public void setNoches(int noches) {
            this.noches = noches;
        }

        @Override
        public String toString() {
            return "Habitacion Reservada: " + habitacion.getTipo() + " (" + noches + " noches)";
        }
    }

