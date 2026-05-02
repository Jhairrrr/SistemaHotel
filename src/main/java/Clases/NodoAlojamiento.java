/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class NodoAlojamiento {
    private NodoAlojamiento sgte;
    private Alojamiento info;
    
    public NodoAlojamiento getSgte() {
        return sgte;
    }

    public void setSgte(NodoAlojamiento sgte) {
        this.sgte = sgte;
    }

    public Alojamiento getInfo() {
        return info;
    }

    public void setInfo(Alojamiento info) {
        this.info = info;
    }
    
    public NodoAlojamiento() {
    }

    public NodoAlojamiento(NodoAlojamiento sgte, Alojamiento info) {
        this.sgte = sgte;
        this.info = info;
    }
}
