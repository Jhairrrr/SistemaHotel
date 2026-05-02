package Repositorios;

/**
 *
 * @author Marco
 */
import Clases.Trabajador;
import Clases.ListaEnlazada;
import java.io.*;

public class TrabajadorRepositorio implements IRepositorio<Trabajador> {

    // Ruta de tu archivo txt de trabajadores
    private final String RUTA_ARCHIVO = com.mycompany.hoteel.Hoteel.archivoTrabajadores;

    @Override
    public void guardarEnArchivo(Trabajador tra) {
        try (FileWriter fw = new FileWriter(RUTA_ARCHIVO, true); BufferedWriter bw = new BufferedWriter(fw); PrintWriter pw = new PrintWriter(bw)) {

            // Guardamos el trabajador separado por comas
            pw.println(
                    tra.getCodigoTra() + ","
                    + tra.getNombre() + ","
                    + tra.getApellido() + ","
                    + tra.getDni() + ","
                    + tra.getDireccion() + ","
                    + tra.getFechaNac() + ","
                    + tra.getTelefono() + ","
                    + tra.getCargo() + ","
                    + tra.getSalario() + ","
                    + tra.getTurno()
            );
        } catch (IOException e) {
            System.err.println("Error al guardar trabajador: " + e.getMessage());
        }
    }

    @Override
    public ListaEnlazada<Trabajador> recuperarTodos() {
        ListaEnlazada<Trabajador> lista = new ListaEnlazada<>();
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(",");
                if (datos.length >= 10) {
                    Trabajador tra = new Trabajador(
                            datos[1], // Nombre (String)
                            datos[2], // Apellido (String)
                            Integer.parseInt(datos[3]), // DNI (int) -> ¡Aquí estaba el error!
                            datos[6], // Telefono (String)
                            datos[4], // Direccion (String)
                            datos[5], // Fecha Nacimiento (String)
                            true, // Genero (boolean)
                            datos[7], // Cargo (String)
                            Double.parseDouble(datos[8]), // Salario (double)
                            datos[9] // Turno (String)
                    );
                    tra.setCodigoTra(datos[0]); // El codigo lo seteamos aparte

                    lista.insertar(tra);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al recuperar trabajadores: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public void actualizarEnArchivo(Trabajador objetoModificado) {
        // Por ahora lo dejamos vacío. Si luego necesitas modificar un trabajador, usaremos este método.
    }

}
