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

/**
 *
 * @author User
 */
public class ListaHabitaciones {
    private int numHabitacion;
    private NodoHabitacion cab;

    public ListaHabitaciones() {
        this.cab = null;
    }

    public int getNumHabitacion() {
        return numHabitacion;
    }

    public void setNumHabitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
    }

    public NodoHabitacion getCab() {
        return cab;
    }

    public void setCab(NodoHabitacion cab) {
        this.cab = cab;
    }
    public void agregarHabitacion(Habitacion h) {
        NodoHabitacion nuevo = new NodoHabitacion(h);
        nuevo.setSgte(cab);
        cab = nuevo;
    }

    public Habitacion buscar(int numero) {
        NodoHabitacion aux = cab;
        while (aux != null) {
            if (aux.getInfo().getnHabitacion() == numero) {
                return aux.getInfo();
            }
            aux = aux.getSgte();
        }
        return null;
    }
    public void mostrarHabitaciones() {
        NodoHabitacion aux = cab;
        while (aux != null) {
            System.out.println(aux.getInfo());
            aux = aux.getSgte();
        }
    }
    
    public void guardarHabitacionEnArchivo(Habitacion hab) {
        try (FileWriter fw = new FileWriter(Hoteel.archivoHabitaciones, true); 
             BufferedWriter bw = new BufferedWriter(fw); 
             PrintWriter pw = new PrintWriter(bw)) {
            
            pw.println(
                hab.getnHabitacion() + "," +
                hab.getTipo() + "," +
                hab.getPagoNoche() + "," +
                hab.getEstado()
            );

        } catch (IOException e) {
            System.out.println("Error al escribir en archivo: " + e.getMessage());
        }
    }

    public void recuperarHabitaciones() {
        try (BufferedReader br = new BufferedReader(new FileReader(com.mycompany.hoteel.Hoteel.archivoHabitaciones))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                
                if (datos.length >= 4) {
                    try {
                        int nHabitacion = Integer.parseInt(datos[0]);
                        double pagoNoche = Double.parseDouble(datos[2]);
                        
                        // Manejar estado nulo o vacío
                        String estado = datos[3];
                        if (estado == null || estado.equals("null") || estado.trim().isEmpty()) {
                            estado = "Disponible";
                        }
                        
                        Habitacion hab = new Habitacion(
                            nHabitacion,  // numero habitacion
                            datos[1],     // tipo
                            pagoNoche,    // pago por noche
                            estado        // estado
                        );
                        this.agregarHabitacion(hab);
                    } catch (NumberFormatException e) {
                        System.out.println("Error al parsear datos numéricos en línea: " + linea);
                    }
                } else {
                    System.out.println("Línea con formato incorrecto: " + linea);
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer archivo habitaciones: " + e.getMessage());
        }
    }
}
