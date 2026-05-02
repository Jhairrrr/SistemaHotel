package Clases;
/**
 *
 * @author Marco
 */
public class Administrador extends Trabajador {
    
    private String usuario;
    private String contra;

    public Administrador() {
    }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getContra() { return contra; }
    public void setContra(String contra) { this.contra = contra; }

    // Constructor que respeta el orden exacto del Padre
    public Administrador(String usuario, String contra, String nombre, String apellido, 
                         int dni, String telefono, String direccion, String fechaNac, 
                         boolean genero, String cargo, double salario, String turno) {

        super(nombre, apellido, dni, telefono, direccion, fechaNac, genero, cargo, salario, turno);
        this.usuario = usuario;
        this.contra = contra;
    }

    @Override
    public String toString() {
        return "Administrador{" + "usuario=" + usuario + ", contra=" + contra + '}';
    }
}