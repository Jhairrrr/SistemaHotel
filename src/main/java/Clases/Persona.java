package Clases;
/**
 *
 * @author Marco
 */
public abstract class Persona {    
    protected String nombre;
    protected String apellido;
    protected int dni;
    protected String telefono;
    protected String direccion;
    protected String fechaNac;
    protected boolean genero;

    public Persona() {
    }

    public Persona(String nombre, String apellido, int dni, String telefono, String direccion, String fechaNac, boolean genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.direccion = direccion;
        this.fechaNac = fechaNac;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(String fechaNac) {
        this.fechaNac = fechaNac;
    }

    public boolean isGenero() {
        return genero;
    }

    public void setGenero(boolean genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "nombre='" + nombre + "', apellido='" + apellido + "', dni=" + dni + 
               ", telefono='" + telefono + "', direccion='" + direccion + 
               "', fechaNac='" + fechaNac + "', genero=" + (genero ? "Masculino" : "Femenino");
    }
}