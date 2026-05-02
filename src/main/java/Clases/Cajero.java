package Clases;
/**
 *
 * @author Marco
 */
public class Cajero extends Trabajador {

    public Cajero() {
    }

    // Constructor que respeta el orden exacto del Padre (incluyendo el boolean genero)
    public Cajero(String nombre, String apellido, int dni, String telefono, String direccion, 
                  String fechaNac, boolean genero, String cargo, double salario, String turno) {
        
        super(nombre, apellido, dni, telefono, direccion, fechaNac, genero, cargo, salario, turno);
    }
}