/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
/**
 *
 * @author Marco
 */
import com.mycompany.hoteel.Hoteel;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author USUARIO
 */
public class ListaReservas {

    private NodoReserva cab;
    private int nReser;

    public ListaReservas() {
        cab = null;
        nReser = 0;
    }

    public NodoReserva getCab() {
        return cab;
    }

    public void setCab(NodoReserva cab) {
        this.cab = cab;
    }

    public int getnReser() {
        return nReser;
    }

    public void setnReser(int nReser) {
        this.nReser = nReser;
    }

    public void agregarReserva(Reserva r) {
        NodoReserva nuevo = new NodoReserva(r);
        if (cab == null) {
            cab = nuevo;
        } else {
            NodoReserva aux = cab;
            while (aux.getSgte() != null) {
                aux = aux.getSgte();
            }
            aux.setSgte(nuevo);
        }
    }

    public void mostrarReservas() {
        NodoReserva aux = cab;
        while (aux != null) {
            System.out.println(aux.getReserva());
            aux = aux.getSgte();
        }
    }

    public double calcularIngresosTotales() {
        double total = 0;
        NodoReserva aux = cab;
        while (aux != null) {
            total += aux.getReserva().calcularTotal();
            aux = aux.getSgte();
        }
        return total;
    }
    
    public void guardarReservaEnArchivo(Reserva reserva) {
        try (FileWriter fw = new FileWriter(Hoteel.archivoReservas, true); 
             BufferedWriter bw = new BufferedWriter(fw); 
             PrintWriter pw = new PrintWriter(bw)) {
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            
            pw.println(
                reserva.getCodigo() + "," +
                reserva.getCliente().getCodigoCli() + "," +
                reserva.getTrabajador().getCodigoTra() + "," +
                sdf.format(reserva.getFechaEntrada()) + "," +
                sdf.format(reserva.getFechaSalida()) + "," +
                reserva.getEstado()
            );

        } catch (IOException e) {
            System.out.println("Error al escribir en archivo: " + e.getMessage());
        }
    }

    public void recuperarReservas() {
        try (BufferedReader br = new BufferedReader(new FileReader(Hoteel.archivoReservas))) {
            String linea;
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                
                int codigo = Integer.parseInt(datos[0]);
                Date fechaEntrada = sdf.parse(datos[3]);
                Date fechaSalida = sdf.parse(datos[4]);
                
                // Por simplicidad, creo objetos basicos
                Cliente cliente = new Cliente();
                cliente.setCodigoCli(datos[1]);
                
                Trabajador trabajador = new Trabajador();
                trabajador.setCodigoTra(datos[2]);
                
                Reserva reserva = new Reserva(
                    codigo,
                    cliente,
                    trabajador,
                    fechaEntrada,
                    fechaSalida,
                    datos[5]  // estado
                );
                
                this.agregarReserva(reserva);
            }
        } catch (Exception e) {
            System.out.println("Error al leer archivo reservas: " + e.getMessage());
        }
    }
}
