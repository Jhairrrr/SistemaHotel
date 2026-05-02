/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Marco
 */
public class ClienteAlojado extends Persona {
    private int codigo;
    private String correo;
    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public ClienteAlojado() {
    }

    public ClienteAlojado(int codigo, String correo) {
        this.codigo = codigo;
        this.correo = correo;
    }

    public ClienteAlojado(int codigo, String correo, String nombre, String apellido, int dni, String telefono, String direccion, String fechaNac, boolean genero) {
        super(nombre, apellido, dni, telefono, direccion, fechaNac, genero);
        this.codigo = codigo;
        this.correo = correo;
    }

    @Override
    public String toString() {
        super.toString();
        return "ClienteAlojado{" + "codigo=" + codigo + ", correo=" + correo + '}';
    }
    
    public void leerClienteAlojado() {
    //    super.leerPersona();
        this.codigo = Hotel.leerEntero("Ingrese codigo del cliente alojado:");
        this.correo = Hotel.leerTexto("Ingrese correo electronico:");
    }
}
