package daw.code.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase responsable de inicializar la base de datos del sistema.
 * <p>
 * Crea las tablas necesarias si no existen al arrancar la aplicación.
 * Utiliza PostgreSQL como motor de base de datos.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class DatabaseInitializer {

    /**
     * Constructor privado para evitar instanciación directa.
     */
    private DatabaseInitializer() {}

    /**
     * Inicializa la base de datos creando todas las tablas requeridas.
     * <p>
     * Tablas creadas:
     * <ul>
     *   <li>{@code generos} - Catálogo de géneros de videojuegos</li>
     *   <li>{@code videojuegos} - Información principal de cada videojuego</li>
     *   <li>{@code partidas} - Registro de sesiones de juego del usuario</li>
     * </ul>
     * </p>
     */
    public static void initialize() {
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {

            // Tabla de géneros
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS generos (
                    id SERIAL PRIMARY KEY,
                    nombre TEXT NOT NULL UNIQUE
                )
            """);

            // Tabla principal de videojuegos
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS videojuegos (
                    id SERIAL PRIMARY KEY,
                    titulo TEXT NOT NULL,
                    desarrollador TEXT NOT NULL,
                    anio_lanzamiento INTEGER,
                    genero_id INTEGER,
                    plataforma TEXT,
                    estado TEXT CHECK(estado IN ('Por jugar','En progreso','Completado','Abandonado')) DEFAULT 'Por jugar',
                    puntuacion INTEGER CHECK(puntuacion BETWEEN 0 AND 10),
                    horas_jugadas REAL DEFAULT 0,
                    descripcion TEXT,
                    FOREIGN KEY (genero_id) REFERENCES generos(id)
                )
            """);

            // Tabla de partidas/sesiones
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS partidas (
                    id SERIAL PRIMARY KEY,
                    videojuego_id INTEGER NOT NULL,
                    fecha DATE NOT NULL,
                    duracion_horas REAL NOT NULL,
                    notas TEXT,
                    FOREIGN KEY (videojuego_id) REFERENCES videojuegos(id) ON DELETE CASCADE
                )
            """);

            insertarGenerosIniciales(stmt);

        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    /**
     * Inserta géneros predeterminados en la tabla de géneros.
     * <p>
     * Los géneros se insertan solo si no existen previamente.
     * </p>
     *
     * @param stmt el {@link Statement} activo para ejecutar las inserciones
     * @throws SQLException si ocurre un error durante la inserción
     */
    private static void insertarGenerosIniciales(Statement stmt) throws SQLException {
        String[] generos = {
            "Acción", "Aventura", "RPG", "Estrategia", "Simulación",
            "Deportes", "Carreras", "Terror", "Plataformas", "Puzzle",
            "Shooter", "Lucha", "MMORPG", "Indie", "Sandbox"
        };
        for (String g : generos) {
            stmt.execute("INSERT INTO generos (nombre) VALUES ('" + g + "') ON CONFLICT (nombre) DO NOTHING");
        }
    }
}
