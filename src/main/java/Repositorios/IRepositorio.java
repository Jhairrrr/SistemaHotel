package Repositorios;

import Clases.ListaEnlazada;

/**
 *
 * @author Marco
 */
public interface IRepositorio<T> {
    void guardarEnArchivo(T objeto);
    ListaEnlazada<T> recuperarTodos();
    void actualizarEnArchivo(T objetoModificado);
    
}
