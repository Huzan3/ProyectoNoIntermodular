package daw.code.controller;

import daw.code.exceptions.DatabaseException;
import daw.code.exceptions.VideojuegoNotFoundException;
import daw.code.models.Videojuego;
import daw.code.service.VideojuegoService;
import daw.code.utils.AlertUtils;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controlador principal de la vista de la colección de videojuegos.
 * <p>
 * Gestiona la tabla principal, las acciones de búsqueda y filtrado,
 * y la navegación hacia las vistas de formulario y detalle.
 * Es el controlador central de la arquitectura MVC de la aplicación.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class MainController implements Initializable {

    // ===================== FXML - Barra superior =====================

    /** Campo de texto para buscar videojuegos por título. */
    @FXML private TextField txtBuscar;

    /** ComboBox para filtrar por estado. */
    @FXML private ComboBox<String> cmbFiltroEstado;

    /** Botón para añadir nuevo videojuego. */
    @FXML private Button btnNuevo;

    /** Botón para editar el videojuego seleccionado. */
    @FXML private Button btnEditar;

    /** Botón para eliminar el videojuego seleccionado. */
    @FXML private Button btnEliminar;

    /** Botón para ver detalles y partidas del videojuego. */
    @FXML private Button btnDetalle;

    // ===================== FXML - Tabla =====================

    /** Tabla principal de videojuegos. */
    @FXML private TableView<Videojuego> tablaVideojuegos;

    /** Columna de título. */
    @FXML private TableColumn<Videojuego, String> colTitulo;

    /** Columna de desarrollador. */
    @FXML private TableColumn<Videojuego, String> colDesarrollador;

    /** Columna de año de lanzamiento. */
    @FXML private TableColumn<Videojuego, Integer> colAnio;

    /** Columna de género. */
    @FXML private TableColumn<Videojuego, String> colGenero;

    /** Columna de plataforma. */
    @FXML private TableColumn<Videojuego, String> colPlataforma;

    /** Columna de estado. */
    @FXML private TableColumn<Videojuego, String> colEstado;

    /** Columna de puntuación. */
    @FXML private TableColumn<Videojuego, Integer> colPuntuacion;

    /** Columna de horas jugadas. */
    @FXML private TableColumn<Videojuego, Double> colHoras;

    // ===================== FXML - Estadísticas =====================

    /** Label con el total de juegos. */
    @FXML private Label lblTotalJuegos;

    /** Label con juegos completados. */
    @FXML private Label lblCompletados;

    /** Label con horas totales. */
    @FXML private Label lblHorasTotales;

    // ===================== Lógica =====================

    /** Servicio de videojuegos. */
    private final VideojuegoService videojuegoService = new VideojuegoService();

    /** Lista observable vinculada a la tabla. */
    private final ObservableList<Videojuego> listaObservable = FXCollections.observableArrayList();

    /**
     * Inicializa el controlador al cargar la vista.
     * Configura las columnas de la tabla, el filtro y carga los datos.
     *
     * @param url            la URL del recurso FXML
     * @param resourceBundle el bundle de recursos
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configurarColumnas();
        configurarFiltro();
        cargarVideojuegos();
        tablaVideojuegos.setItems(listaObservable);
    }

    /**
     * Configura los cell value factories de cada columna de la tabla.
     */
    private void configurarColumnas() {
        colTitulo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTitulo()));
        colDesarrollador.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDesarrollador()));
        colAnio.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getAnioLanzamiento()).asObject());
        colGenero.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getGeneroNombre()));
        colPlataforma.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPlataforma()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colPuntuacion.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getPuntuacion()).asObject());
        colHoras.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getHorasJugadas()).asObject());
    }

    /**
     * Configura el ComboBox de filtro por estado con las opciones disponibles.
     */
    private void configurarFiltro() {
        cmbFiltroEstado.setItems(FXCollections.observableArrayList(
            "Todos", "Por jugar", "En progreso", "Completado", "Abandonado"
        ));
        cmbFiltroEstado.setValue("Todos");
    }

    /**
     * Carga todos los videojuegos desde el servicio y actualiza la tabla.
     */
    private void cargarVideojuegos() {
        try {
            List<Videojuego> lista = videojuegoService.obtenerTodos();
            listaObservable.setAll(lista);
            actualizarEstadisticas(lista);
        } catch (DatabaseException e) {
            AlertUtils.mostrarError("Error de base de datos", e.getMessage());
        }
    }

    /**
     * Actualiza los labels de estadísticas con los datos de la lista actual.
     *
     * @param lista la lista de videojuegos a analizar
     */
    private void actualizarEstadisticas(List<Videojuego> lista) {
        lblTotalJuegos.setText(String.valueOf(lista.size()));
        long completados = lista.stream()
            .filter(v -> "Completado".equals(v.getEstado())).count();
        lblCompletados.setText(String.valueOf(completados));
        double horas = lista.stream()
            .mapToDouble(Videojuego::getHorasJugadas).sum();
        lblHorasTotales.setText(String.format("%.1f", horas));
    }

    /**
     * Maneja el evento del botón Buscar y del campo de texto.
     * Filtra la lista por título según el texto introducido.
     */
    @FXML
    private void onBuscar() {
        String texto = txtBuscar.getText().trim();
        try {
            List<Videojuego> resultado = texto.isEmpty()
                ? videojuegoService.obtenerTodos()
                : videojuegoService.buscarPorTitulo(texto);
            listaObservable.setAll(resultado);
            actualizarEstadisticas(resultado);
        } catch (DatabaseException e) {
            AlertUtils.mostrarError("Error al buscar", e.getMessage());
        }
    }

    /**
     * Maneja el evento del ComboBox de filtro por estado.
     * Filtra la lista según el estado seleccionado.
     */
    @FXML
    private void onFiltrar() {
        String estado = cmbFiltroEstado.getValue();
        try {
            List<Videojuego> resultado = videojuegoService.filtrarPorEstado(estado);
            listaObservable.setAll(resultado);
            actualizarEstadisticas(resultado);
        } catch (DatabaseException e) {
            AlertUtils.mostrarError("Error al filtrar", e.getMessage());
        }
    }

    /**
     * Abre la ventana del formulario para añadir un nuevo videojuego.
     */
    @FXML
    private void onNuevo() {
        abrirFormulario(null);
    }

    /**
     * Abre la ventana del formulario para editar el videojuego seleccionado.
     * Muestra una advertencia si no hay ninguno seleccionado.
     */
    @FXML
    private void onEditar() {
        Videojuego seleccionado = tablaVideojuegos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            AlertUtils.mostrarAdvertencia("Sin selección", "Selecciona un videojuego para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    /**
     * Elimina el videojuego seleccionado tras confirmación del usuario.
     */
    @FXML
    private void onEliminar() {
        Videojuego seleccionado = tablaVideojuegos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            AlertUtils.mostrarAdvertencia("Sin selección", "Selecciona un videojuego para eliminar.");
            return;
        }
        boolean confirmar = AlertUtils.confirmar("Eliminar videojuego",
            "¿Estás seguro de que deseas eliminar \"" + seleccionado.getTitulo() + "\"?\n" +
            "También se borrarán todas sus partidas registradas.");
        if (confirmar) {
            try {
                videojuegoService.eliminar(seleccionado.getId());
                cargarVideojuegos();
                AlertUtils.mostrarInfo("Eliminado", "Videojuego eliminado correctamente.");
            } catch (VideojuegoNotFoundException | DatabaseException e) {
                AlertUtils.mostrarError("Error al eliminar", e.getMessage());
            }
        }
    }

    /**
     * Abre la vista de detalle del videojuego seleccionado.
     */
    @FXML
    private void onVerDetalle() {
        Videojuego seleccionado = tablaVideojuegos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            AlertUtils.mostrarAdvertencia("Sin selección", "Selecciona un videojuego para ver su detalle.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/detalle_view.fxml"));
            Parent root = loader.load();
            DetalleController ctrl = loader.getController();
            ctrl.setVideojuego(seleccionado);
            Stage stage = new Stage();
            stage.setTitle("Detalle: " + seleccionado.getTitulo());
            stage.setScene(new Scene(root, 750, 600));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            cargarVideojuegos(); // Recargar por si cambió
        } catch (IOException e) {
            AlertUtils.mostrarError("Error", "No se pudo abrir el detalle: " + e.getMessage());
        }
    }

    /**
     * Abre la ventana del formulario para crear o editar un videojuego.
     *
     * @param videojuego el videojuego a editar, o {@code null} para creación nueva
     */
    private void abrirFormulario(Videojuego videojuego) {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/formulario_view.fxml"));
            Parent root = loader.load();
            FormularioController ctrl = loader.getController();
            ctrl.setVideojuego(videojuego);
            Stage stage = new Stage();
            stage.setTitle(videojuego == null ? "Añadir videojuego" : "Editar videojuego");
            stage.setScene(new Scene(root, 600, 500));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            cargarVideojuegos();
        } catch (IOException e) {
            AlertUtils.mostrarError("Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }
}
