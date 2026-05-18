package daw.code.dao;

import daw.code.exceptions.DatabaseException;
import daw.code.models.Partida;

import java.util.List;

/**
 * Interfaz DAO para las operaciones CRUD de partidas o sesiones de juego.
 * <p>
 * Define el contrato de acceso a datos para la entidad {@link Partida},
 * permitiendo registrar, consultar y eliminar sesiones de juego.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public interface PartidaDAO {

    /**
     * Registra una nueva partida en la base de datos.
     *
     * @param partida la partida a registrar
     * @throws DatabaseException si ocurre un error de base de datos
     */
    void insertar(Partida partida) throws DatabaseException;

    /**
     * Obtiene todas las partidas registradas de un videojuego específico.
     *
     * @param videojuegoId el id del videojuego
     * @return lista de partidas del videojuego
     * @throws DatabaseException si ocurre un error de base de datos
     */
    List<Partida> obtenerPorVideojuego(int videojuegoId) throws DatabaseException;

    /**
     * Obtiene todas las partidas registradas en el sistema.
     *
     * @return lista completa de partidas
     * @throws DatabaseException si ocurre un error de base de datos
     */
    List<Partida> obtenerTodas() throws DatabaseException;

    /**
     * Elimina una partida por su identificador.
     *
     * @param id el id de la partida a eliminar
     * @throws DatabaseException si ocurre un error de base de datos
     */
    void eliminar(int id) throws DatabaseException;
}
