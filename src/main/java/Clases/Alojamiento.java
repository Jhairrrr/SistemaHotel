/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class Alojamiento {
    private int codigo;
    private String fechaEntrada;
    private String fechaSalida;
    private int numNoches;
    private int numHuespedes;
    private Cliente cli;
    private Trabajador tra;
    private Habitacion hab;
    private double montoPago;
    private double descuento;
    private double igv;
    
    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(String fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public int getNumNoches() {
        return numNoches;
    }

    public void setNumNoches(int numNoches) {
        this.numNoches = numNoches;
    }

    public int getNumHuespedes() {
        return numHuespedes;
    }

    public void setNumHuespedes(int numHuespedes) {
        this.numHuespedes = numHuespedes;
    }

    public Cliente getCli() {
        return cli;
    }

    public void setCli(Cliente cli) {
        this.cli = cli;
    }

    public Trabajador getTra() {
        return tra;
    }

    public void setTra(Trabajador tra) {
        this.tra = tra;
    }

    public Habitacion getHab() {
        return hab;
    }

    public void setHab(Habitacion hab) {
        this.hab = hab;
    }
    
    
    public Alojamiento() {
    }

    public Alojamiento(int codigo, String fechaEntrada, String fechaSalida, int numNoches, int numHuespedes, Cliente cli, Trabajador tra, Habitacion hab) {
        this.codigo = codigo;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numNoches = numNoches;
        this.numHuespedes = numHuespedes;
        this.cli = cli;
        this.tra = tra;
        this.hab = hab;
    }

    public Alojamiento(int codigo, String fechaEntrada, String fechaSalida) {
        this.codigo = codigo;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
    }

    @Override
    public String toString() {
        return "Alojamiento{" + "codigo=" + codigo + ", fechaEntrada=" + fechaEntrada + ", fechaSalida=" + fechaSalida + ", numNoches=" + numNoches + ", numHuespedes=" + numHuespedes + ", cli=" + cli + ", tra=" + tra + ", hab=" + hab + '}';
    }
    

    
    public void leerAlojamiento() {
        this.codigo = Hotel.leerEntero("Ingrese codigo del alojamiento:");
        this.fechaEntrada = Hotel.leerTexto("Ingrese fecha de entrada (dd/mm/yyyy):");
        this.fechaSalida = Hotel.leerTexto("Ingrese fecha de salida (dd/mm/yyyy):");
        this.numNoches = Hotel.leerEntero("Ingrese numero de noches:");
        this.numHuespedes = Hotel.leerEntero("Ingrese numero de huespedes:");
    }

}
