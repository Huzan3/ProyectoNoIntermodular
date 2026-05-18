package daw.code.exceptions;

/**
 * Excepción personalizada que encapsula errores de acceso a la base de datos.
 * <p>
 * Se lanza cuando ocurre un fallo en las operaciones CRUD con la base de datos
 * PostgreSQL, proporcionando mensajes más descriptivos al usuario.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class DatabaseException extends Exception {

    /**
     * Construye la excepción con un mensaje y la causa original.
     *
     * @param mensaje descripción del error
     * @param causa   excepción original que provocó el fallo
     */
    public DatabaseException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /**
     * Construye la excepción solo con un mensaje descriptivo.
     *
     * @param mensaje descripción del error
     */
    public DatabaseException(String mensaje) {
        super(mensaje);
    }
}
