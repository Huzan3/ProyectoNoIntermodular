package daw.code.service;

import daw.code.dao.VideojuegoDAO;
import daw.code.dao.impl.VideojuegoDAOImpl;
import daw.code.exceptions.DatabaseException;
import daw.code.exceptions.VideojuegoNotFoundException;
import daw.code.models.Videojuego;

import java.util.List;

/**
 * Servicio de negocio para la gestión de videojuegos.
 * <p>
 * Actúa como capa intermedia entre el controlador y el DAO,
 * aplicando validaciones y reglas de negocio antes de delegar
 * en la capa de persistencia.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class VideojuegoService {

    /** DAO para el acceso a datos de videojuegos. */
    private final VideojuegoDAO videojuegoDAO;

    /**
     * Construye el servicio con su implementación DAO por defecto.
     */
    public VideojuegoService() {
        this.videojuegoDAO = new VideojuegoDAOImpl();
    }

    /**
     * Valida y guarda un nuevo videojuego en el sistema.
     * <p>
     * Verifica que el título y el desarrollador no estén vacíos,
     * y que la puntuación esté en el rango válido (0-10).
     * </p>
     *
     * @param videojuego el videojuego a guardar
     * @throws IllegalArgumentException si los datos no son válidos
     * @throws DatabaseException        si ocurre un error de persistencia
     */
    public void guardar(Videojuego videojuego) throws DatabaseException {
        validarVideojuego(videojuego);
        videojuegoDAO.insertar(videojuego);
    }

    /**
     * Obtiene la lista completa de videojuegos de la colección.
     *
     * @return lista de todos los videojuegos
     * @throws DatabaseException si ocurre un error de persistencia
     */
    public List<Videojuego> obtenerTodos() throws DatabaseException {
        return videojuegoDAO.obtenerTodos();
    }

    /**
     * Obtiene un videojuego por su identificador.
     *
     * @param id el identificador del videojuego
     * @return el videojuego encontrado
     * @throws VideojuegoNotFoundException si no existe
     * @throws DatabaseException           si ocurre un error de persistencia
     */
    public Videojuego obtenerPorId(int id) throws VideojuegoNotFoundException, DatabaseException {
        return videojuegoDAO.obtenerPorId(id);
    }

    /**
     * Valida y actualiza los datos de un videojuego existente.
     *
     * @param videojuego el videojuego con los datos actualizados
     * @throws IllegalArgumentException    si los datos no son válidos
     * @throws VideojuegoNotFoundException si el videojuego no existe
     * @throws DatabaseException           si ocurre un error de persistencia
     */
    public void actualizar(Videojuego videojuego) throws VideojuegoNotFoundException, DatabaseException {
        validarVideojuego(videojuego);
        videojuegoDAO.actualizar(videojuego);
    }

    /**
     * Elimina un videojuego del sistema.
     *
     * @param id el identificador del videojuego a eliminar
     * @throws VideojuegoNotFoundException si no existe
     * @throws DatabaseException           si ocurre un error de persistencia
     */
    public void eliminar(int id) throws VideojuegoNotFoundException, DatabaseException {
        videojuegoDAO.eliminar(id);
    }

    /**
     * Busca videojuegos por fragmento de título.
     *
     * @param titulo el texto a buscar en el título
     * @return lista de videojuegos coincidentes
     * @throws DatabaseException si ocurre un error de persistencia
     */
    public List<Videojuego> buscarPorTitulo(String titulo) throws DatabaseException {
        return videojuegoDAO.buscarPorTitulo(titulo);
    }

    /**
     * Filtra los videojuegos por estado en la colección.
     *
     * @param estado el estado a filtrar
     * @return lista de videojuegos con ese estado
     * @throws DatabaseException si ocurre un error de persistencia
     */
    public List<Videojuego> filtrarPorEstado(String estado) throws DatabaseException {
        if (estado == null || estado.equals("Todos")) {
            return videojuegoDAO.obtenerTodos();
        }
        return videojuegoDAO.obtenerPorEstado(estado);
    }

    /**
     * Valida los datos básicos de un videojuego antes de persistirlo.
     *
     * @param v el videojuego a validar
     * @throws IllegalArgumentException si algún campo obligatorio es inválido
     */
    private void validarVideojuego(Videojuego v) {
        if (v.getTitulo() == null || v.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (v.getDesarrollador() == null || v.getDesarrollador().isBlank()) {
            throw new IllegalArgumentException("El desarrollador no puede estar vacío.");
        }
        if (v.getPuntuacion() < 0 || v.getPuntuacion() > 10) {
            throw new IllegalArgumentException("La puntuación debe estar entre 0 y 10.");
        }
        if (v.getHorasJugadas() < 0) {
            throw new IllegalArgumentException("Las horas jugadas no pueden ser negativas.");
        }
    }
}
