/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author USUARIO
 */
public class ListaHabitacionesReservadas {

    private NodoHabitacionReservada cab;

    public ListaHabitacionesReservadas() {
        cab = null;
    }

    public NodoHabitacionReservada getCab() {
        return cab;
    }

    public void setCab(NodoHabitacionReservada cab) {
        this.cab = cab;
    }

    public void agregarHabitacion(HabitacionReservada h) {
        NodoHabitacionReservada nuevo = new NodoHabitacionReservada(h);
        if (cab == null) {
            cab = nuevo;
        } else {
            NodoHabitacionReservada aux = cab;
            while (aux.getSgte() != null) {
                aux = aux.getSgte();
            }
            aux.setSgte(nuevo);
        }
    }

    public HabitacionReservada buscar(int numero) {
        NodoHabitacionReservada aux = cab;
        while (aux != null) {
            if (aux.getHabitacionReservada().getHabitacion().getnHabitacion() == numero) {
                return aux.getHabitacionReservada();
            }
            aux = aux.getSgte();
        }
        return null;
    }

    public boolean eliminar(int numero) {
        if (cab == null) {
            return false;
        }

        if (cab.getHabitacionReservada().getHabitacion().getnHabitacion() == numero) {
            cab = cab.getSgte();
            return true;
        }

        NodoHabitacionReservada aux = cab;
        while (aux.getSgte() != null) {
            if (aux.getSgte().getHabitacionReservada().getHabitacion().getnHabitacion() == numero) {
                aux.setSgte(aux.getSgte().getSgte());
                return true;
            }
            aux = aux.getSgte();
        }

        return false;
    }

    // Cantidad de habitaciones reservadas
    public int cantidad() {
        int c = 0;
        NodoHabitacionReservada aux = cab;
        while (aux != null) {
            c++;
            aux = aux.getSgte();
        }
        return c;
    }

    public void mostrarHabitaciones() {
        NodoHabitacionReservada aux = cab;
        while (aux != null) {
            System.out.println(aux.getHabitacionReservada());
            aux = aux.getSgte();
        }
    }
}
