package daw.code.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

/**
 * Clase de utilidades para mostrar cuadros de diálogo en JavaFX.
 * <p>
 * Proporciona métodos estáticos para mostrar alertas de información,
 * advertencia, error y confirmación de forma consistente en toda
 * la aplicación.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class AlertUtils {

    /**
     * Constructor privado para evitar instanciación.
     */
    private AlertUtils() {}

    /**
     * Muestra una alerta de información al usuario.
     *
     * @param titulo  el título de la ventana de alerta
     * @param mensaje el mensaje a mostrar
     */
    public static void mostrarInfo(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /**
     * Muestra una alerta de error al usuario.
     *
     * @param titulo  el título de la ventana de alerta
     * @param mensaje el mensaje de error
     */
    public static void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /**
     * Muestra una alerta de advertencia al usuario.
     *
     * @param titulo  el título de la ventana
     * @param mensaje el mensaje de advertencia
     */
    public static void mostrarAdvertencia(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /**
     * Muestra un diálogo de confirmación y devuelve la respuesta del usuario.
     *
     * @param titulo   el título del diálogo
     * @param mensaje  el mensaje de confirmación
     * @return {@code true} si el usuario pulsó OK/Aceptar; {@code false} en caso contrario
     */
    public static boolean confirmar(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        Optional<ButtonType> resultado = alert.showAndWait();
        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }
}
