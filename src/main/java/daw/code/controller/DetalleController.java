package daw.code.controller;

import daw.code.exceptions.DatabaseException;
import daw.code.models.Partida;
import daw.code.models.Videojuego;
import daw.code.service.PartidaService;
import daw.code.service.VideojuegoService;
import daw.code.utils.AlertUtils;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controlador de la vista de detalle de un videojuego.
 * <p>
 * Muestra toda la información del videojuego seleccionado y gestiona
 * el historial de partidas: permite registrar nuevas sesiones de juego
 * y eliminar sesiones existentes.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class DetalleController implements Initializable {

    // ===================== FXML - Datos del videojuego =====================

    /** Label con el título del videojuego. */
    @FXML private Label lblTitulo;

    /** Label con el desarrollador. */
    @FXML private Label lblDesarrollador;

    /** Label con el año de lanzamiento. */
    @FXML private Label lblAnio;

    /** Label con el género. */
    @FXML private Label lblGenero;

    /** Label con la plataforma. */
    @FXML private Label lblPlataforma;

    /** Label con el estado en la colección. */
    @FXML private Label lblEstado;

    /** Label con la puntuación personal. */
    @FXML private Label lblPuntuacion;

    /** Label con las horas totales jugadas. */
    @FXML private Label lblHoras;

    /** Área de texto con la descripción del videojuego. */
    @FXML private TextArea txtDescripcion;

    // ===================== FXML - Registro de partida =====================

    /** DatePicker para la fecha de la nueva partida. */
    @FXML private DatePicker dpFecha;

    /** Campo de texto para la duración de la sesión en horas. */
    @FXML private TextField txtDuracion;

    /** Área de texto para notas de la sesión. */
    @FXML private TextArea txtNotas;

    // ===================== FXML - Tabla de partidas =====================

    /** Tabla que muestra el historial de partidas del videojuego. */
    @FXML private TableView<Partida> tablaPartidas;

    /** Columna de fecha de la partida. */
    @FXML private TableColumn<Partida, String> colFecha;

    /** Columna de duración de la partida. */
    @FXML private TableColumn<Partida, Double> colDuracion;

    /** Columna de notas de la partida. */
    @FXML private TableColumn<Partida, String> colNotas;

    // ===================== Lógica =====================

    /** Servicio de partidas. */
    private final PartidaService partidaService = new PartidaService();

    /** Servicio de videojuegos (para actualizar horas totales). */
    private final VideojuegoService videojuegoService = new VideojuegoService();

    /** Lista observable de partidas vinculada a la tabla. */
    private final ObservableList<Partida> listaPartidas = FXCollections.observableArrayList();

    /** Videojuego cuyo detalle se está visualizando. */
    private Videojuego videojuego;

    /**
     * Inicializa el controlador configurando las columnas de la tabla de partidas.
     *
     * @param url            URL del recurso FXML
     * @param resourceBundle bundle de recursos
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configurarColumnas();
        dpFecha.setValue(LocalDate.now());
        tablaPartidas.setItems(listaPartidas);
    }

    /**
     * Configura los cell value factories de la tabla de partidas.
     */
    private void configurarColumnas() {
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFecha()));
        colDuracion.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getDuracionHoras()).asObject());
        colNotas.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNotas()));
    }

    /**
     * Establece el videojuego a mostrar y carga sus datos y partidas.
     *
     * @param videojuego el videojuego a visualizar
     */
    public void setVideojuego(Videojuego videojuego) {
        this.videojuego = videojuego;
        mostrarDatosVideojuego();
        cargarPartidas();
    }

    /**
     * Rellena los labels de información con los datos del videojuego.
     */
    private void mostrarDatosVideojuego() {
        lblTitulo.setText(videojuego.getTitulo());
        lblDesarrollador.setText(videojuego.getDesarrollador());
        lblAnio.setText(String.valueOf(videojuego.getAnioLanzamiento()));
        lblGenero.setText(videojuego.getGeneroNombre());
        lblPlataforma.setText(videojuego.getPlataforma());
        lblEstado.setText(videojuego.getEstado());
        lblPuntuacion.setText(videojuego.getPuntuacion() + "/10");
        lblHoras.setText(videojuego.getHorasJugadas() + " h");
        txtDescripcion.setText(videojuego.getDescripcion() != null ? videojuego.getDescripcion() : "");
        txtDescripcion.setEditable(false);
    }

    /**
     * Carga las partidas del videojuego actual y las muestra en la tabla.
     */
    private void cargarPartidas() {
        try {
            List<Partida> partidas = partidaService.obtenerPorVideojuego(videojuego.getId());
            listaPartidas.setAll(partidas);
        } catch (DatabaseException e) {
            AlertUtils.mostrarError("Error", "No se pudieron cargar las partidas.");
        }
    }

    /**
     * Registra una nueva partida con los datos del formulario.
     * Actualiza automáticamente las horas totales del videojuego.
     */
    @FXML
    private void onRegistrarPartida() {
        try {
            double duracion = Double.parseDouble(txtDuracion.getText().trim());
            String fecha = dpFecha.getValue().toString();
            String notas = txtNotas.getText().trim();

            Partida partida = new Partida(0, videojuego.getId(), videojuego.getTitulo(),
                fecha, duracion, notas);
            partidaService.registrar(partida);

            // Actualizar horas totales del videojuego
            videojuego.setHorasJugadas(videojuego.getHorasJugadas() + duracion);
            videojuegoService.actualizar(videojuego);
            lblHoras.setText(videojuego.getHorasJugadas() + " h");

            txtDuracion.clear();
            txtNotas.clear();
            dpFecha.setValue(LocalDate.now());
            cargarPartidas();
            AlertUtils.mostrarInfo("Partida registrada", "Sesión guardada correctamente.");

        } catch (NumberFormatException e) {
            AlertUtils.mostrarAdvertencia("Dato inválido", "La duración debe ser un número válido (ej: 1.5).");
        } catch (IllegalArgumentException e) {
            AlertUtils.mostrarAdvertencia("Datos incompletos", e.getMessage());
        } catch (Exception e) {
            AlertUtils.mostrarError("Error", e.getMessage());
        }
    }

    /**
     * Elimina la partida seleccionada en la tabla tras confirmación.
     */
    @FXML
    private void onEliminarPartida() {
        Partida seleccionada = tablaPartidas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            AlertUtils.mostrarAdvertencia("Sin selección", "Selecciona una partida para eliminar.");
            return;
        }
        boolean ok = AlertUtils.confirmar("Eliminar partida",
            "¿Eliminar la sesión del " + seleccionada.getFecha() + "?");
        if (ok) {
            try {
                partidaService.eliminar(seleccionada.getId());
                // Restar horas al videojuego
                videojuego.setHorasJugadas(
                    Math.max(0, videojuego.getHorasJugadas() - seleccionada.getDuracionHoras()));
                videojuegoService.actualizar(videojuego);
                lblHoras.setText(videojuego.getHorasJugadas() + " h");
                cargarPartidas();
            } catch (Exception e) {
                AlertUtils.mostrarError("Error", e.getMessage());
            }
        }
    }

    /**
     * Cierra la ventana de detalle.
     */
    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblTitulo.getScene().getWindow();
        stage.close();
    }
}
