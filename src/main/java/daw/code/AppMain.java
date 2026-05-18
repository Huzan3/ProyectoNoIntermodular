package daw.code;

import daw.code.config.DatabaseInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación de Gestión de Videojuegos.
 * <p>
 * Punto de entrada de la aplicación JavaFX. Se encarga de:
 * <ul>
 * <li>Inicializar la base de datos PostgreSQL con las tablas necesarias.</li>
 * <li>Cargar la vista principal desde el archivo FXML correspondiente.</li>
 * <li>Mostrar la ventana principal de la aplicación.</li>
 * </ul>
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class AppMain extends Application {


    @Override
    public void start(Stage primaryStage) throws Exception {
        // Inicializar tablas de la base de datos
        DatabaseInitializer.initialize();

        // Cargar la vista principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/main_view.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("GameManager - Gestión de Videojuegos");
        primaryStage.setScene(new Scene(root, 1100, 700));
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
