package Clases;
/**
 *
 * @author Marco
 */
public class Trabajador extends Persona {
    private static int contadorCodigo = 1;
    private String codigoTra;
    private String cargo;
    private double salario;
    private String turno;

    public Trabajador() {
        this.codigoTra = generarCodigo();
    }

    public Trabajador(String nombre, String apellido, int dni, String telefono, String direccion, String fechaNac, boolean genero, String cargo, double salario, String turno) {
        super(nombre, apellido, dni, telefono, direccion, fechaNac, genero);
        this.codigoTra = generarCodigo();
        this.cargo = cargo;
        this.salario = salario;
        this.turno = turno;
    }

    public static int getContadorCodigo() {
        return contadorCodigo;
    }

    public static void setContadorCodigo(int contadorCodigo) {
        Trabajador.contadorCodigo = contadorCodigo;
    }

    public String getCodigoTra() {
        return codigoTra;
    }

    public void setCodigoTra(String codigoTra) {
        this.codigoTra = codigoTra;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    private String generarCodigo() {
        return "T" + String.format("%03d", contadorCodigo++);
    }

    public int getCodigoNumerico() {
        return Integer.parseInt(codigoTra.substring(1));
    }

    @Override
    public String toString() {
        return "Trabajador{" + super.toString() + ", codigoTra='" + codigoTra + "', cargo='" + cargo + "', salario=" + salario + ", turno='" + turno + "'}";
    }
}