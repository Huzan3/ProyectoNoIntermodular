package daw.code.dao;

import daw.code.exceptions.DatabaseException;
import daw.code.exceptions.VideojuegoNotFoundException;
import daw.code.models.Videojuego;

import java.util.List;

/**
 * Interfaz DAO (Data Access Object) para las operaciones CRUD de videojuegos.
 * <p>
 * Define el contrato que deben cumplir las implementaciones de acceso
 * a datos para la entidad {@link Videojuego}.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public interface VideojuegoDAO {

    /**
     * Inserta un nuevo videojuego en la base de datos.
     *
     * @param videojuego el videojuego a insertar
     * @throws DatabaseException si ocurre un error de base de datos
     */
    void insertar(Videojuego videojuego) throws DatabaseException;

    /**
     * Obtiene todos los videojuegos registrados en la base de datos.
     *
     * @return lista con todos los videojuegos
     * @throws DatabaseException si ocurre un error de base de datos
     */
    List<Videojuego> obtenerTodos() throws DatabaseException;

    /**
     * Busca un videojuego por su identificador único.
     *
     * @param id el identificador del videojuego
     * @return el videojuego encontrado
     * @throws VideojuegoNotFoundException si no existe un videojuego con ese id
     * @throws DatabaseException           si ocurre un error de base de datos
     */
    Videojuego obtenerPorId(int id) throws VideojuegoNotFoundException, DatabaseException;

    /**
     * Actualiza los datos de un videojuego existente.
     *
     * @param videojuego el videojuego con los datos actualizados
     * @throws VideojuegoNotFoundException si el videojuego no existe
     * @throws DatabaseException           si ocurre un error de base de datos
     */
    void actualizar(Videojuego videojuego) throws VideojuegoNotFoundException, DatabaseException;

    /**
     * Elimina un videojuego de la base de datos por su identificador.
     *
     * @param id el identificador del videojuego a eliminar
     * @throws VideojuegoNotFoundException si el videojuego no existe
     * @throws DatabaseException           si ocurre un error de base de datos
     */
    void eliminar(int id) throws VideojuegoNotFoundException, DatabaseException;

    /**
     * Busca videojuegos cuyo título contenga el texto especificado.
     *
     * @param titulo fragmento del título a buscar
     * @return lista de videojuegos que coinciden con la búsqueda
     * @throws DatabaseException si ocurre un error de base de datos
     */
    List<Videojuego> buscarPorTitulo(String titulo) throws DatabaseException;

    /**
     * Obtiene los videojuegos filtrados por estado.
     *
     * @param estado el estado a filtrar ("Por jugar", "En progreso", etc.)
     * @return lista de videojuegos con ese estado
     * @throws DatabaseException si ocurre un error de base de datos
     */
    List<Videojuego> obtenerPorEstado(String estado) throws DatabaseException;
}
