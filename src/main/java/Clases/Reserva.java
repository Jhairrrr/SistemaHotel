/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author USUARIO
 */
import java.util.Date;
import java.text.SimpleDateFormat;

public class Reserva {

    private int codigo;
    private Cliente cliente;
    private Trabajador trabajador;
    private Date fechaEntrada;
    private Date fechaSalida;
    private String estado; // Reservada, Activa, Cancelada, Finalizada
    private ListaHabitacionesReservadas listaHabitaciones;

    public Reserva(int codigo, Cliente cliente, Trabajador trabajador, Date fechaEntrada, Date fechaSalida, String estado) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.trabajador = trabajador;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.estado = estado;
        this.listaHabitaciones = new ListaHabitacionesReservadas();
    }

    public Reserva() {
        this.listaHabitaciones = new ListaHabitacionesReservadas();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public Date getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(Date fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ListaHabitacionesReservadas getListaHabitaciones() {
        return listaHabitaciones;
    }

    public double calcularTotal() {
        double total = 0;
        NodoHabitacionReservada aux = listaHabitaciones.getCab();
        while (aux != null) {
            total += aux.getHabitacionReservada().getHabitacion().getPagoNoche() * aux.getHabitacionReservada().getNoches();
            aux = aux.getSgte();
        }
        return total;
    }
    
    public Habitacion getHabitacion() {
        // Retorna la primera habitacion de la reserva
        if (listaHabitaciones.getCab() != null) {
            return listaHabitaciones.getCab().getHabitacionReservada().getHabitacion();
        }
        return null;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "Reserva [Codigo: " + codigo
                + ", Cliente: " + cliente.getNombre()
                + ", Estado: " + estado
                + ", Entrada: " + sdf.format(fechaEntrada)
                + ", Salida: " + sdf.format(fechaSalida)
                + ", Total: $" + calcularTotal() + "]";
    }
}

