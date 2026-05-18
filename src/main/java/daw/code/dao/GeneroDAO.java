package daw.code.dao;

import daw.code.exceptions.DatabaseException;
import daw.code.models.Genero;

import java.util.List;

/**
 * Interfaz DAO para las operaciones de acceso a datos de géneros.
 * <p>
 * Define las operaciones básicas de consulta sobre el catálogo
 * de géneros de videojuegos.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public interface GeneroDAO {

    /**
     * Obtiene todos los géneros disponibles en el catálogo.
     *
     * @return lista de todos los géneros
     * @throws DatabaseException si ocurre un error de base de datos
     */
    List<Genero> obtenerTodos() throws DatabaseException;

    /**
     * Busca un género por su identificador único.
     *
     * @param id el identificador del género
     * @return el género encontrado, o {@code null} si no existe
     * @throws DatabaseException si ocurre un error de base de datos
     */
    Genero obtenerPorId(int id) throws DatabaseException;
}
