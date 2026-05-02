package Clases;
/**
 *
 * @author Marco
 */

public class Cliente extends Persona {
    private static int contadorCodigo = 1; 
    private String codigoCli;
    private String correo;

    public Cliente() {
        this.codigoCli = generarCodigo();
    }

    public Cliente(String nombre, String apellido, int dni, String telefono, String direccion, String fechaNac, boolean genero, String correo) {
        super(nombre, apellido, dni, telefono, direccion, fechaNac, genero);
        this.codigoCli = generarCodigo();
        this.correo = correo;
    }

    public static int getContadorCodigo() {
        return contadorCodigo;
    }

    public static void setContadorCodigo(int contadorCodigo) {
        Cliente.contadorCodigo = contadorCodigo;
    }

    public String getCodigoCli() {
        return codigoCli;
    }

    public void setCodigoCli(String codigoCli) {
        this.codigoCli = codigoCli;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    private String generarCodigo() {
        return "C" + String.format("%03d", contadorCodigo++);
    }

    public int getCodigoNumerico() {
        return Integer.parseInt(codigoCli.substring(1));
    }

    @Override
    public String toString() {
        return "Cliente{" + super.toString() + ", codigoCli='" + codigoCli + "', correo='" + correo + "'}";
    }
}