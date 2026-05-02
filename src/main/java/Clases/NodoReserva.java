/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author USUARIO
 */
public class NodoReserva {

    private Reserva reserva;
    private NodoReserva sgte;

    public NodoReserva() {
    }

    public NodoReserva(Reserva reserva) {
        this.reserva = reserva;
        this.sgte = null;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public NodoReserva getSgte() {
        return sgte;
    }

    public void setSgte(NodoReserva sgte) {
        this.sgte = sgte;
    }
}
