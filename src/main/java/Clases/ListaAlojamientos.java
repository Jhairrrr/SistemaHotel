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
import Repositorios.ClienteRepositorio;
import Repositorios.TrabajadorRepositorio;

/**
 *
 * @author Jeampierre
 */
public class ListaAlojamientos {
    private int numAlojamiento;
    private NodoAlojamiento cab;
    
    public int getNumAlojamiento() {
        return numAlojamiento;
    }

    public void setNumAlojamiento(int numAlojamiento) {
        this.numAlojamiento = numAlojamiento;
    }

    public NodoAlojamiento getCab() {
        return cab;
    }

    public void setCab(NodoAlojamiento cab) {
        this.cab = cab;
    }
    
    public ListaAlojamientos() {
    }

    public ListaAlojamientos(int numAlojamiento, NodoAlojamiento cab) {
        this.numAlojamiento = numAlojamiento;
        this.cab = cab;
    }
    
    public void agregarAlojamiento(Alojamiento alojamiento) {
        NodoAlojamiento nuevo = new NodoAlojamiento();
        nuevo.setInfo(alojamiento);
        nuevo.setSgte(null);
        
        if (cab == null) {
            cab = nuevo;
        } else {
            NodoAlojamiento aux = cab;
            while (aux.getSgte() != null) {
                aux = aux.getSgte();
            }
            aux.setSgte(nuevo);
        }
        numAlojamiento++;
    }
    
    public void guardarAlojamientoEnArchivo(Alojamiento aloj) {
        try (FileWriter fw = new FileWriter(Hoteel.archivoAlojamientos, true); 
             BufferedWriter bw = new BufferedWriter(fw); 
             PrintWriter pw = new PrintWriter(bw)) {
            
            pw.println(
                aloj.getCodigo() + "," +
                aloj.getFechaEntrada() + "," +
                aloj.getFechaSalida() + "," +
                aloj.getNumNoches() + "," +
                aloj.getNumHuespedes() + "," +
                (aloj.getCli() != null ? aloj.getCli().getCodigoCli() : "") + "," +
                (aloj.getTra() != null ? aloj.getTra().getCodigoTra() : "") + "," +
                (aloj.getHab() != null ? aloj.getHab().getnHabitacion() : "")
            );

        } catch (IOException e) {
            System.out.println("Error al escribir en archivo: " + e.getMessage());
        }
    }

    public void recuperarAlojamientos() {
        try (BufferedReader br = new BufferedReader(new FileReader(com.mycompany.hoteel.Hoteel.archivoAlojamientos))) {
            String linea;
            
            // Instanciamos los repositorios mágicos para buscar los datos completos
            ClienteRepositorio repoCli = new ClienteRepositorio();
            TrabajadorRepositorio repoTra = new TrabajadorRepositorio();
            ListaEnlazada<Cliente> listaC = repoCli.recuperarTodos();
            ListaEnlazada<Trabajador> listaT = repoTra.recuperarTodos();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                
                if (datos.length >= 8) {
                    try {
                        int codigo = Integer.parseInt(datos[0]);
                        int numNoches = Integer.parseInt(datos[3]);
                        int numHuespedes = Integer.parseInt(datos[4]);
                        
                        // Buscar cliente real
                        Cliente cliente = new Cliente();
                        if (!datos[5].isEmpty()) {
                            cliente.setCodigoCli(datos[5]);
                            Nodo<Cliente> auxC = listaC.getCab();
                            while(auxC != null) {
                                if(auxC.getInfo().getCodigoCli().equals(datos[5])) {
                                    cliente = auxC.getInfo();
                                    break;
                                }
                                auxC = auxC.getSgte();
                            }
                        }
                        
                        // Buscar trabajador real
                        Trabajador trabajador = new Trabajador();
                        if (!datos[6].isEmpty()) {
                            trabajador.setCodigoTra(datos[6]);
                            Nodo<Trabajador> auxT = listaT.getCab();
                            while(auxT != null) {
                                if(auxT.getInfo().getCodigoTra().equals(datos[6])) {
                                    trabajador = auxT.getInfo();
                                    break;
                                }
                                auxT = auxT.getSgte();
                            }
                        }
                        
                        // Buscar habitación real
                        Habitacion habitacion = new Habitacion();
                        if (!datos[7].isEmpty()) {
                            int numeroHabitacion = Integer.parseInt(datos[7]);
                            habitacion.setnHabitacion(numeroHabitacion);
                            if (Hotel.getInstance().getListaH() != null) {
                                Habitacion habitacionCompleta = Hotel.getInstance().getListaH().buscar(numeroHabitacion);
                                if (habitacionCompleta != null) {
                                    habitacion = habitacionCompleta;
                                }
                            }
                        }
                        
                        Alojamiento aloj = new Alojamiento(
                            codigo, datos[1], datos[2], numNoches, numHuespedes, cliente, trabajador, habitacion
                        );
                        
                        this.agregarAlojamiento(aloj);
                    } catch (NumberFormatException e) {
                        System.out.println("Error numérico en línea: " + linea);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer archivo alojamientos: " + e.getMessage());
        }
    }   
    
    public NodoAlojamiento buscarAlojamiento(int codigo) {
        NodoAlojamiento actual = cab;
        while (actual != null) {
            if (actual.getInfo().getCodigo() == codigo) {
                return actual;
            }
            actual = actual.getSgte();
        }
        return null;
    }
    
    public boolean eliminarAlojamiento(int codigo) {
        if (cab == null) {
            return false;
        }
        
        // Si es el primer nodo
        if (cab.getInfo().getCodigo() == codigo) {
            cab = cab.getSgte();
            numAlojamiento--;
            return true;
        }
        
        // Buscar en el resto de la lista
        NodoAlojamiento actual = cab;
        while (actual.getSgte() != null) {
            if (actual.getSgte().getInfo().getCodigo() == codigo) {
                actual.setSgte(actual.getSgte().getSgte());
                numAlojamiento--;
                return true;
            }
            actual = actual.getSgte();
        }
        
        return false;
    }
}
