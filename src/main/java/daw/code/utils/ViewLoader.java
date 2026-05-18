package daw.code.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Utilidad para cargar y abrir vistas FXML en la aplicación.
 * <p>
 * Centraliza la carga de archivos FXML y la apertura de nuevas
 * ventanas modales o principales, evitando código duplicado en
 * los controladores.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class ViewLoader {

    /**
     * Constructor privado para evitar instanciación.
     */
    private ViewLoader() {
    }

    /**
     * Abre una nueva ventana modal a partir de un archivo FXML.
     *
     * @param fxmlPath   ruta al archivo FXML dentro del classpath
     * @param titulo     título de la nueva ventana
     * @param ownerStage ventana propietaria (para centrar la modal)
     * @return el {@link FXMLLoader} usado, permitiendo acceder al controlador
     * @throws IOException si el archivo FXML no puede cargarse
     */
    public static FXMLLoader abrirVentanaModal(String fxmlPath, String titulo, Stage ownerStage)
            throws IOException {
        FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(fxmlPath));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setTitle(titulo);
        stage.setScene(new Scene(root));
        stage.initModality(Modality.WINDOW_MODAL);
        if (ownerStage != null) {
            stage.initOwner(ownerStage);
        }
        stage.showAndWait();
        return loader;
    }

    /**
     * Carga un archivo FXML y devuelve su raíz como {@link Parent}.
     *
     * @param fxmlPath ruta al archivo FXML dentro del classpath
     * @return el nodo raíz de la vista cargada
     * @throws IOException si el archivo no puede cargarse
     */
    public static Parent cargarVista(String fxmlPath) throws IOException {
        FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(fxmlPath));
        return loader.load();
    }
}
