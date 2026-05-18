package daw.code.exceptions;

/**
 * Excepción personalizada lanzada cuando no se encuentra un videojuego
 * con el identificador o criterio especificado en la base de datos.
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class VideojuegoNotFoundException extends Exception {

    /**
     * Construye la excepción con un mensaje descriptivo.
     *
     * @param mensaje descripción del error
     */
    public VideojuegoNotFoundException(String mensaje) {
        super(mensaje);
    }
}
