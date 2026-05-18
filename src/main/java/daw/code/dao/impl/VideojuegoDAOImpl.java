package daw.code.dao.impl;

import daw.code.config.DatabaseConfig;
import daw.code.dao.VideojuegoDAO;
import daw.code.exceptions.DatabaseException;
import daw.code.exceptions.VideojuegoNotFoundException;
import daw.code.models.Videojuego;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de {@link VideojuegoDAO} usando JDBC y SQLite.
 * <p>
 * Realiza todas las operaciones CRUD sobre la tabla {@code videojuegos}
 * de la base de datos, con JOINs a la tabla {@code generos} para
 * obtener el nombre del género en las consultas.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class VideojuegoDAOImpl implements VideojuegoDAO {

    /**
     * Consulta SQL base con JOIN para obtener el nombre del género.
     */
    private static final String SELECT_BASE =
        """
        SELECT v.id, v.titulo, v.desarrollador, v.anio_lanzamiento,
               v.genero_id, g.nombre AS genero_nombre, v.plataforma,
               v.estado, v.puntuacion, v.horas_jugadas, v.descripcion
        FROM videojuegos v
        LEFT JOIN generos g ON v.genero_id = g.id
        """;

    /**
     * {@inheritDoc}
     * <p>
     * Inserta el videojuego y actualiza su {@code id} con el generado por la BD.
     * </p>
     */
    @Override
    public void insertar(Videojuego videojuego) throws DatabaseException {
        String sql = """
            INSERT INTO videojuegos (titulo, desarrollador, anio_lanzamiento,
                genero_id, plataforma, estado, puntuacion, horas_jugadas, descripcion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, videojuego.getTitulo());
            ps.setString(2, videojuego.getDesarrollador());
            ps.setInt(3, videojuego.getAnioLanzamiento());
            ps.setInt(4, videojuego.getGeneroId());
            ps.setString(5, videojuego.getPlataforma());
            ps.setString(6, videojuego.getEstado());
            ps.setInt(7, videojuego.getPuntuacion());
            ps.setDouble(8, videojuego.getHorasJugadas());
            ps.setString(9, videojuego.getDescripcion());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                videojuego.setId(keys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al insertar videojuego: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Videojuego> obtenerTodos() throws DatabaseException {
        List<Videojuego> lista = new ArrayList<>();
        String sql = SELECT_BASE + " ORDER BY v.titulo ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearVideojuego(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener videojuegos: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Videojuego obtenerPorId(int id) throws VideojuegoNotFoundException, DatabaseException {
        String sql = SELECT_BASE + " WHERE v.id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearVideojuego(rs);
            }
            throw new VideojuegoNotFoundException("No se encontró videojuego con id: " + id);

        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener videojuego por id: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void actualizar(Videojuego videojuego) throws VideojuegoNotFoundException, DatabaseException {
        String sql = """
            UPDATE videojuegos SET titulo=?, desarrollador=?, anio_lanzamiento=?,
                genero_id=?, plataforma=?, estado=?, puntuacion=?, horas_jugadas=?, descripcion=?
            WHERE id=?
        """;
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, videojuego.getTitulo());
            ps.setString(2, videojuego.getDesarrollador());
            ps.setInt(3, videojuego.getAnioLanzamiento());
            ps.setInt(4, videojuego.getGeneroId());
            ps.setString(5, videojuego.getPlataforma());
            ps.setString(6, videojuego.getEstado());
            ps.setInt(7, videojuego.getPuntuacion());
            ps.setDouble(8, videojuego.getHorasJugadas());
            ps.setString(9, videojuego.getDescripcion());
            ps.setInt(10, videojuego.getId());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new VideojuegoNotFoundException(
                    "No existe videojuego con id: " + videojuego.getId());
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al actualizar videojuego: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminar(int id) throws VideojuegoNotFoundException, DatabaseException {
        String sql = "DELETE FROM videojuegos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new VideojuegoNotFoundException("No existe videojuego con id: " + id);
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al eliminar videojuego: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Videojuego> buscarPorTitulo(String titulo) throws DatabaseException {
        List<Videojuego> lista = new ArrayList<>();
        String sql = SELECT_BASE + " WHERE v.titulo LIKE ? ORDER BY v.titulo ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + titulo + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearVideojuego(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al buscar por título: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Videojuego> obtenerPorEstado(String estado) throws DatabaseException {
        List<Videojuego> lista = new ArrayList<>();
        String sql = SELECT_BASE + " WHERE v.estado = ? ORDER BY v.titulo ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearVideojuego(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al filtrar por estado: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * Convierte una fila de {@link ResultSet} en un objeto {@link Videojuego}.
     *
     * @param rs el {@link ResultSet} posicionado en la fila deseada
     * @return el videojuego construido a partir del resultado
     * @throws SQLException si ocurre un error al leer el ResultSet
     */
    private Videojuego mapearVideojuego(ResultSet rs) throws SQLException {
        return new Videojuego(
            rs.getInt("id"),
            rs.getString("titulo"),
            rs.getString("desarrollador"),
            rs.getInt("anio_lanzamiento"),
            rs.getInt("genero_id"),
            rs.getString("genero_nombre"),
            rs.getString("plataforma"),
            rs.getString("estado"),
            rs.getInt("puntuacion"),
            rs.getDouble("horas_jugadas"),
            rs.getString("descripcion")
        );
    }
}
