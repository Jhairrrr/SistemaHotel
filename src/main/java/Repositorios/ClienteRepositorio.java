package Repositorios;
/**
 *
 * @author Marco
 */
import Clases.Cliente;
import Clases.ListaEnlazada;
import java.io.*;

public class ClienteRepositorio implements IRepositorio<Cliente> {

    
    private final String RUTA_ARCHIVO = com.mycompany.hoteel.Hoteel.archivoClientes;

    @Override
    public void guardarEnArchivo(Cliente cli) {
        try (FileWriter fw = new FileWriter(RUTA_ARCHIVO, true); 
             BufferedWriter bw = new BufferedWriter(fw); 
             PrintWriter pw = new PrintWriter(bw)) {
            
            String generoTexto = cli.isGenero() ? "Masculino" : "Femenino";
            
            pw.println(
                    cli.getCodigoCli() + "," 
                    + cli.getNombre() + ","
                    + cli.getApellido() + ","
                    + cli.getDni() + "," 
                    + cli.getCorreo() + "," 
                    + cli.getTelefono() + "," 
                    + cli.getDireccion() + ","
                    + cli.getFechaNac() + "," +
                    generoTexto
            );
        } catch (IOException e) {
            System.err.println("Error al guardar cliente: " + e.getMessage());
        }
    }

    @Override
    public ListaEnlazada<Cliente> recuperarTodos() {
        ListaEnlazada<Cliente> lista = new ListaEnlazada<>();
        
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()) return lista; // Retorna lista vacía si no hay archivo

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                
                String[] datos = linea.split(",");
                if (datos.length >= 9) { // Ajustado a la cantidad real de datos guardados
                    try {
                        int dni = Integer.parseInt(datos[3]);
                        boolean genero = datos[8].equalsIgnoreCase("Masculino");
                        
                        Cliente cli = new Cliente(
                            datos[1], datos[2], dni, datos[5], 
                            datos[6], datos[7], genero, datos[4]
                        );
                        
                        cli.setCodigoCli(datos[0]); 
                        
                        lista.insertar(cli);
                    } catch (NumberFormatException e) {
                        System.err.println("Error parseando números: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public void actualizarEnArchivo(Cliente clienteModificado) {
        // 1. Recuperar todos a memoria
        ListaEnlazada<Cliente> todos = recuperarTodos();
        
        // 2. Sobrescribir el archivo completo desde cero
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA_ARCHIVO, false))) {
            
            Clases.Nodo<Cliente> actual = todos.getCab();
            while (actual != null) {
                Cliente cli = actual.getInfo();
                
                // Si encontramos al que queremos modificar, usamos los datos nuevos
                if (cli.getCodigoCli().equals(clienteModificado.getCodigoCli())) {
                    cli = clienteModificado; 
                }
                
                String generoTexto = cli.isGenero() ? "Masculino" : "Femenino";
                pw.println(
                    cli.getCodigoCli() + "," + cli.getNombre() + "," + cli.getApellido() + "," +
                    cli.getDni() + "," + cli.getCorreo() + "," + cli.getTelefono() + "," +
                    cli.getDireccion() + "," + cli.getFechaNac() + "," + generoTexto
                );
                
                actual = actual.getSgte();
            }
        } catch (IOException e) {
            System.err.println("Error al actualizar archivo: " + e.getMessage());
        }
    }
}