package daw.code.service;

import daw.code.dao.PartidaDAO;
import daw.code.dao.impl.PartidaDAOImpl;
import daw.code.exceptions.DatabaseException;
import daw.code.models.Partida;

import java.util.List;

/**
 * Servicio de negocio para la gestión de partidas (sesiones de juego).
 * <p>
 * Valida y delega las operaciones sobre partidas al DAO correspondiente.
 * También actualiza las horas jugadas del videojuego asociado
 * al registrar una nueva sesión.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class PartidaService {

    /** DAO para el acceso a datos de partidas. */
    private final PartidaDAO partidaDAO;

    /**
     * Construye el servicio con la implementación DAO por defecto.
     */
    public PartidaService() {
        this.partidaDAO = new PartidaDAOImpl();
    }

    /**
     * Valida y registra una nueva partida de juego.
     *
     * @param partida la partida a registrar
     * @throws IllegalArgumentException si los datos son inválidos
     * @throws DatabaseException        si ocurre un error de persistencia
     */
    public void registrar(Partida partida) throws DatabaseException {
        validarPartida(partida);
        partidaDAO.insertar(partida);
    }

    /**
     * Obtiene todas las partidas registradas para un videojuego.
     *
     * @param videojuegoId el id del videojuego
     * @return lista de partidas del videojuego
     * @throws DatabaseException si ocurre un error de persistencia
     */
    public List<Partida> obtenerPorVideojuego(int videojuegoId) throws DatabaseException {
        return partidaDAO.obtenerPorVideojuego(videojuegoId);
    }

    /**
     * Obtiene el historial completo de partidas de la colección.
     *
     * @return lista de todas las partidas registradas
     * @throws DatabaseException si ocurre un error de persistencia
     */
    public List<Partida> obtenerTodas() throws DatabaseException {
        return partidaDAO.obtenerTodas();
    }

    /**
     * Elimina una partida del historial.
     *
     * @param id el identificador de la partida a eliminar
     * @throws DatabaseException si ocurre un error de persistencia
     */
    public void eliminar(int id) throws DatabaseException {
        partidaDAO.eliminar(id);
    }

    /**
     * Valida los campos obligatorios de una partida.
     *
     * @param p la partida a validar
     * @throws IllegalArgumentException si algún campo es inválido
     */
    private void validarPartida(Partida p) {
        if (p.getVideojuegoId() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un videojuego válido.");
        }
        if (p.getFecha() == null || p.getFecha().isBlank()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía.");
        }
        if (p.getDuracionHoras() <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que 0.");
        }
    }
}
