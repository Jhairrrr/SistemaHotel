/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class NodoClienteAloj {
    private NodoClienteAloj sgte;
    private ClienteAlojado info;
    
    public NodoClienteAloj getSgte() {
        return sgte;
    }

    public void setSgte(NodoClienteAloj sgte) {
        this.sgte = sgte;
    }

    public ClienteAlojado getInfo() {
        return info;
    }

    public void setInfo(ClienteAlojado info) {
        this.info = info;
    }
    
    public NodoClienteAloj() {
    }

    public NodoClienteAloj(NodoClienteAloj sgte, ClienteAlojado info) {
        this.sgte = sgte;
        this.info = info;
    }
    
}
