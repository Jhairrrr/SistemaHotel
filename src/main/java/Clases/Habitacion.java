/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class Habitacion {
    private int nHabitacion; 
    private String tipo;        
    private double pagoNoche; 
    private String estado; //Disponible, Ocupada, Reservada

    public Habitacion() {
    }

    public Habitacion(int nHabitacion, String tipo, double pagoNoche, String estado) {
        this.nHabitacion = nHabitacion;
        this.tipo = tipo;
        this.pagoNoche = pagoNoche;
        this.estado = estado;
    }

    public int getnHabitacion() {
        return nHabitacion;
    }

    public void setnHabitacion(int nHabitacion) {
        this.nHabitacion = nHabitacion;
    }
    
    public void setnHabitacion(String nHabitacion) {
        try {
            this.nHabitacion = Integer.parseInt(nHabitacion);
        } catch (NumberFormatException e) {
            this.nHabitacion = 0;
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPagoNoche() {
        return pagoNoche;
    }

    public void setPagoNoche(double pagoNoche) {
        this.pagoNoche = pagoNoche;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Habitacion{" + "nHabitacion=" + nHabitacion + ", tipo=" + tipo + ", pagoNoche=" + pagoNoche + ", estado=" + estado + '}';
    }
    
    public void leerHabitacion (){
        this.nHabitacion = Hotel.leerEntero("Ingrese su numero de habitacion :");
        this.tipo= Hotel.leerTexto("Ingrese su tipo de habitacion:");
        this.pagoNoche= Hotel.leerDouble ("Ingrese su pago por noche :");
        this.estado = Hotel.leerTexto(" Ingrese su estado (D/O/R)");
    }
}
