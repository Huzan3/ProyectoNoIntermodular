package daw.code.dao.impl;

import daw.code.config.DatabaseConfig;
import daw.code.dao.PartidaDAO;
import daw.code.exceptions.DatabaseException;
import daw.code.models.Partida;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de {@link PartidaDAO} usando JDBC y SQLite.
 * <p>
 * Gestiona el registro de sesiones de juego en la tabla {@code partidas},
 * con JOIN a {@code videojuegos} para obtener el título en las consultas.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class PartidaDAOImpl implements PartidaDAO {

    /**
     * {@inheritDoc}
     */
    @Override
    public void insertar(Partida partida) throws DatabaseException {
        String sql = """
            INSERT INTO partidas (videojuego_id, fecha, duracion_horas, notas)
            VALUES (?, ?, ?, ?)
        """;
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, partida.getVideojuegoId());
            ps.setString(2, partida.getFecha());
            ps.setDouble(3, partida.getDuracionHoras());
            ps.setString(4, partida.getNotas());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                partida.setId(keys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al registrar partida: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Partida> obtenerPorVideojuego(int videojuegoId) throws DatabaseException {
        List<Partida> lista = new ArrayList<>();
        String sql = """
            SELECT p.id, p.videojuego_id, v.titulo, p.fecha, p.duracion_horas, p.notas
            FROM partidas p
            JOIN videojuegos v ON p.videojuego_id = v.id
            WHERE p.videojuego_id = ?
            ORDER BY p.fecha DESC
        """;
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, videojuegoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearPartida(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener partidas: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Partida> obtenerTodas() throws DatabaseException {
        List<Partida> lista = new ArrayList<>();
        String sql = """
            SELECT p.id, p.videojuego_id, v.titulo, p.fecha, p.duracion_horas, p.notas
            FROM partidas p
            JOIN videojuegos v ON p.videojuego_id = v.id
            ORDER BY p.fecha DESC
        """;
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearPartida(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener todas las partidas: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminar(int id) throws DatabaseException {
        String sql = "DELETE FROM partidas WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseException("Error al eliminar partida: " + e.getMessage(), e);
        }
    }

    /**
     * Convierte una fila del {@link ResultSet} en un objeto {@link Partida}.
     *
     * @param rs el ResultSet posicionado en la fila
     * @return la partida mapeada
     * @throws SQLException si ocurre un error de lectura
     */
    private Partida mapearPartida(ResultSet rs) throws SQLException {
        return new Partida(
            rs.getInt("id"),
            rs.getInt("videojuego_id"),
            rs.getString("titulo"),
            rs.getString("fecha"),
            rs.getDouble("duracion_horas"),
            rs.getString("notas")
        );
    }
}
