package daw.code.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de configuración para la conexión con la base de datos PostgreSQL.
 * <p>
 * Proporciona métodos para obtener conexiones JDBC con la base de datos
 * local del sistema de gestión de videojuegos.
 * </p>
 *
 * @author Hugo Rodríguez
 * @version 1.0
 */
public class DatabaseConfig {

    /** URL de conexión JDBC para la base de datos PostgreSQL. */
    private static final String URL = "jdbc:postgresql://localhost:5432/GameManager";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    /**
     * Constructor privado para evitar instanciación directa.
     */
    private DatabaseConfig() {}

    /**
     * Obtiene una conexión activa con la base de datos.
     * <p>
     * Se crea una nueva conexión cada vez que se llama al método.
     * </p>
     *
     * @return la conexión {@link Connection} activa con la base de datos
     * @throws SQLException si ocurre un error al establecer la conexión
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
