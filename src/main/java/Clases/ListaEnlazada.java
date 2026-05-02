/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class ListaEnlazada<T> {

    private Nodo<T> cab;
    private int tamaño;

    public ListaEnlazada() {
        this.cab = null;
        this.tamaño = 0;
    }

    public Nodo<T> getCab() {
        return cab;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void insertar(T elemento) {
        Nodo<T> nuevoNodo = new Nodo<>();
        nuevoNodo.setInfo(elemento);
        nuevoNodo.setSgte(null);

        if (cab == null) {
            cab = nuevoNodo;
        } else {
            Nodo<T> aux = cab;
            while (aux.getSgte() != null) {
                aux = aux.getSgte();
            }
            aux.setSgte(nuevoNodo);
        }
        tamaño++;
    }

    public boolean estaVacia() {
        return cab == null;
    }
}
