package daw.code.dao.impl;

import daw.code.config.DatabaseConfig;
import daw.code.dao.GeneroDAO;
import daw.code.exceptions.DatabaseException;
import daw.code.models.Genero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de {@link GeneroDAO} usando JDBC y SQLite.
 * <p>
 * Realiza consultas de lectura sobre la tabla {@code generos}
 * de la base de datos.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class GeneroDAOImpl implements GeneroDAO {

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Genero> obtenerTodos() throws DatabaseException {
        List<Genero> lista = new ArrayList<>();
        String sql = "SELECT id, nombre FROM generos ORDER BY nombre ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Genero(rs.getInt("id"), rs.getString("nombre")));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener géneros: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Genero obtenerPorId(int id) throws DatabaseException {
        String sql = "SELECT id, nombre FROM generos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Genero(rs.getInt("id"), rs.getString("nombre"));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener género por id: " + e.getMessage(), e);
        }
        return null;
    }
}
