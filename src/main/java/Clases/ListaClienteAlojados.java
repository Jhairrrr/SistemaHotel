/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Jeampierre 
 */
public class ListaClienteAlojados {
    private int numClienteAloj;
    private NodoClienteAloj cab;
    
    public int getNumClienteAloj() {
        return numClienteAloj;
    }

    public void setNumClienteAloj(int numClienteAloj) {
        this.numClienteAloj = numClienteAloj;
    }

    public NodoClienteAloj getCab() {
        return cab;
    }

    public void setCab(NodoClienteAloj cab) {
        this.cab = cab;
    }
    
    public ListaClienteAlojados() {
    }

    public ListaClienteAlojados(int numClienteAloj, NodoClienteAloj cab) {
        this.numClienteAloj = numClienteAloj;
        this.cab = cab;
    }
}
