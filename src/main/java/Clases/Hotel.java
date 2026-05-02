package Clases;
/**
 *
 * @author Marco
 */
import java.util.Scanner;

public class Hotel {
    // Singleton instance
    private static Hotel instancia = null;
    
    // Datos del hotel
    private String nombre;
    private String direccion;
    private String telefono;
    private String correo;
    private String ruc;
    static private Scanner sc;

    // Listas del sistema 
    private ListaReservas listaR;
    private ListaHabitaciones listaH;
    private ListaAlojamientos listaA;
    
    // Sesion actual (solo trabajadores/administradores)
    private Trabajador trabajadorActual;
    private String tipoUsuarioActual;
    
    // Constructor privado para Singleton
    private Hotel() {
        sc = new Scanner(System.in);
        listaH = new ListaHabitaciones();
        listaA = new ListaAlojamientos();
        listaR = new ListaReservas(); 
        
        
        recuperarDatos();
    }
    
    // Metodo para obtener la instancia unica
    public static Hotel getInstance() {
        if (instancia == null) {
            instancia = new Hotel();
        }
        return instancia;
    }

    public Hotel(String nombre, String direccion, String telefono, String correo, String ruc, ListaReservas listaR, ListaHabitaciones listaH, ListaAlojamientos listaA) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.ruc = ruc;
        this.listaR = listaR;
        this.listaH = listaH;
        this.listaA = listaA;
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }
    public static Scanner getSc() { return sc; }
    public static void setSc(Scanner sc) { Hotel.sc = sc; }

    public ListaReservas getListaR() { return listaR; }
    public void setListaR(ListaReservas listaR) { this.listaR = listaR; }
    public ListaHabitaciones getListaH() { return listaH; }
    public void setListaH(ListaHabitaciones listaH) { this.listaH = listaH; }
    public ListaAlojamientos getListaA() { return listaA; }
    public void setListaA(ListaAlojamientos listaA) { this.listaA = listaA; }

    @Override
    public String toString() {
        return "Hotel{" + "nombre=" + nombre + ", direccion=" + direccion + ", telefono=" + telefono + ", correo=" + correo + ", ruc=" + ruc + ", listaR=" + listaR + ", listaH=" + listaH + ", listaA=" + listaA + '}';
    }
    
    public static String leerTexto(String mensaje) {
        String valor;
        do {
            System.out.println(mensaje);
            valor = sc.nextLine();
        } while (!(valor.length() > 0));
        return valor;
    }

    public static boolean leerEstado(String mensaje, char valor1, char valor2 ) {
        String valor;
        do {
            System.out.println(mensaje);
            valor = sc.nextLine();
        } while (!(valor.charAt(0) == valor1 || valor.charAt(0) == valor2 ));
        if (valor.equals(valor1)) {
            return true;
        } else {
            return false;
        }
    }

    public static Double leerDouble(String mensaje) {
        Double valor;
        do {
            System.out.println(mensaje);
            valor = sc.nextDouble();
        } while (!(valor > 0));
        return valor;
    }

    public static int leerEntero(String mensaje) {
        int valor;
        do {
            System.out.println(mensaje);
            valor = sc.nextInt();
        } while (!(valor > 0));
        return valor;
    }
    
    public static boolean leerBoolean(String mensaje) {
        String valor;
        do {
            System.out.print(mensaje + " (A/I): ");
            valor = sc.nextLine().trim().toUpperCase();
        } while (!valor.equals("A") && !valor.equals("I"));
        return valor.equals("A");
    }
    
    public void recuperarDatos(){
        this.listaH.recuperarHabitaciones();
        this.listaR.recuperarReservas();

    }
    
    // ========== METODOS DE SESION ==========
    
    public void iniciarSesion(Trabajador trabajador) {
        this.trabajadorActual = trabajador;
        if (trabajador != null) {
            String cargo = trabajador.getCargo().toLowerCase();
            if (cargo.contains("administrador") || cargo.contains("gerente") || cargo.contains("jefe")) {
                this.tipoUsuarioActual = "Administrador";
            } else {
                this.tipoUsuarioActual = "Trabajador";
            }
        }
    }
    
    public void cerrarSesion() {
        this.trabajadorActual = null;
        this.tipoUsuarioActual = null;
    }
    
    public boolean haySesionActiva() {
        return trabajadorActual != null;
    }
    
    public Trabajador getTrabajadorActual() {
        return trabajadorActual;
    }
    
    public String getTipoUsuarioActual() {
        return tipoUsuarioActual;
    }
    
    public String getNombreCompletoTrabajador() {
        if (trabajadorActual != null) {
            return trabajadorActual.getNombre() + " " + trabajadorActual.getApellido();
        }
        return "Sin sesion";
    }
    
    public boolean esAdministrador() {
        return "Administrador".equals(tipoUsuarioActual);
    }
    
    public boolean esTrabajador() {
        return "Trabajador".equals(tipoUsuarioActual);
    }
}