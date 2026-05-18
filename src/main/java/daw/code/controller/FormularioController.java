package daw.code.controller;

import daw.code.exceptions.DatabaseException;
import daw.code.exceptions.VideojuegoNotFoundException;
import daw.code.models.Genero;
import daw.code.models.Videojuego;
import daw.code.service.VideojuegoService;
import daw.code.dao.GeneroDAO;
import daw.code.dao.impl.GeneroDAOImpl;
import daw.code.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controlador del formulario de alta y edición de videojuegos.
 * <p>
 * Gestiona el formulario que permite crear nuevos videojuegos
 * o editar los datos de uno existente. Valida los campos
 * antes de persistir los cambios mediante el servicio.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class FormularioController implements Initializable {

    // ===================== FXML =====================

    /** Campo de texto para el título del videojuego. */
    @FXML private TextField txtTitulo;

    /** Campo de texto para el nombre del desarrollador. */
    @FXML private TextField txtDesarrollador;

    /** Spinner numérico para el año de lanzamiento. */
    @FXML private Spinner<Integer> spnAnio;

    /** ComboBox para seleccionar el género. */
    @FXML private ComboBox<Genero> cmbGenero;

    /** Campo de texto para la plataforma. */
    @FXML private TextField txtPlataforma;

    /** ComboBox para el estado del videojuego en la colección. */
    @FXML private ComboBox<String> cmbEstado;

    /** Spinner para la puntuación personal (0-10). */
    @FXML private Spinner<Integer> spnPuntuacion;

    /** Campo para las horas jugadas. */
    @FXML private TextField txtHoras;

    /** Área de texto para la descripción. */
    @FXML private TextArea txtDescripcion;

    /** Label que muestra el título del formulario (Añadir/Editar). */
    @FXML private Label lblTituloForm;

    /** Botón de guardar. */
    @FXML private Button btnGuardar;

    /** Botón de cancelar. */
    @FXML private Button btnCancelar;

    // ===================== Lógica =====================

    /** Servicio de videojuegos. */
    private final VideojuegoService videojuegoService = new VideojuegoService();

    /** DAO de géneros para cargar el listado. */
    private final GeneroDAO generoDAO = new GeneroDAOImpl();

    /** Videojuego en edición; {@code null} si es una alta nueva. */
    private Videojuego videojuegoEditar;

    /**
     * Inicializa el formulario configurando los controles con sus valores y opciones.
     *
     * @param url            URL del recurso FXML
     * @param resourceBundle bundle de recursos
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configurarSpinners();
        cargarGeneros();
        configurarEstados();
    }

    /**
     * Configura los spinners con sus rangos de valores permitidos.
     */
    private void configurarSpinners() {
        spnAnio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1970, 2030, 2020));
        spnPuntuacion.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 5));
        spnAnio.setEditable(true);
        spnPuntuacion.setEditable(true);
    }

    /**
     * Carga los géneros disponibles desde la base de datos y los asigna al ComboBox.
     */
    private void cargarGeneros() {
        try {
            List<Genero> generos = generoDAO.obtenerTodos();
            cmbGenero.setItems(FXCollections.observableArrayList(generos));
        } catch (DatabaseException e) {
            AlertUtils.mostrarError("Error", "No se pudieron cargar los géneros.");
        }
    }

    /**
     * Configura las opciones del ComboBox de estado.
     */
    private void configurarEstados() {
        cmbEstado.setItems(FXCollections.observableArrayList(
            "Por jugar", "En progreso", "Completado", "Abandonado"
        ));
        cmbEstado.setValue("Por jugar");
    }

    /**
     * Establece el videojuego a editar y rellena los campos del formulario con sus datos.
     * Si se pasa {@code null}, el formulario queda en modo de alta nueva.
     *
     * @param videojuego el videojuego a editar, o {@code null} para nueva alta
     */
    public void setVideojuego(Videojuego videojuego) {
        this.videojuegoEditar = videojuego;
        if (videojuego != null) {
            lblTituloForm.setText("Editar Videojuego");
            txtTitulo.setText(videojuego.getTitulo());
            txtDesarrollador.setText(videojuego.getDesarrollador());
            spnAnio.getValueFactory().setValue(videojuego.getAnioLanzamiento());
            txtPlataforma.setText(videojuego.getPlataforma());
            cmbEstado.setValue(videojuego.getEstado());
            spnPuntuacion.getValueFactory().setValue(videojuego.getPuntuacion());
            txtHoras.setText(String.valueOf(videojuego.getHorasJugadas()));
            txtDescripcion.setText(videojuego.getDescripcion());

            // Seleccionar el género correspondiente
            cmbGenero.getItems().stream()
                .filter(g -> g.getId() == videojuego.getGeneroId())
                .findFirst()
                .ifPresent(cmbGenero::setValue);
        } else {
            lblTituloForm.setText("Añadir Videojuego");
        }
    }

    /**
     * Maneja el evento del botón Guardar.
     * Valida los campos, construye el objeto y llama al servicio.
     */
    @FXML
    private void onGuardar() {
        try {
            Videojuego v = construirVideojuego();

            if (videojuegoEditar == null) {
                videojuegoService.guardar(v);
                AlertUtils.mostrarInfo("Éxito", "Videojuego añadido correctamente.");
            } else {
                v.setId(videojuegoEditar.getId());
                videojuegoService.actualizar(v);
                AlertUtils.mostrarInfo("Éxito", "Videojuego actualizado correctamente.");
            }
            cerrarVentana();

        } catch (IllegalArgumentException e) {
            AlertUtils.mostrarAdvertencia("Datos inválidos", e.getMessage());
        } catch (DatabaseException | VideojuegoNotFoundException e) {
            AlertUtils.mostrarError("Error al guardar", e.getMessage());
        }
    }

    /**
     * Cierra la ventana del formulario sin guardar cambios.
     */
    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    /**
     * Construye un objeto {@link Videojuego} a partir de los valores del formulario.
     *
     * @return el videojuego construido con los datos del formulario
     * @throws IllegalArgumentException si algún campo obligatorio está vacío o es inválido
     */
    private Videojuego construirVideojuego() {
        if (cmbGenero.getValue() == null) {
            throw new IllegalArgumentException("Debes seleccionar un género.");
        }

        double horas;
        try {
            horas = Double.parseDouble(txtHoras.getText().trim().isEmpty() ? "0" : txtHoras.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Las horas jugadas deben ser un número válido.");
        }

        return new Videojuego(
            0,
            txtTitulo.getText().trim(),
            txtDesarrollador.getText().trim(),
            spnAnio.getValue(),
            cmbGenero.getValue().getId(),
            cmbGenero.getValue().getNombre(),
            txtPlataforma.getText().trim(),
            cmbEstado.getValue(),
            spnPuntuacion.getValue(),
            horas,
            txtDescripcion.getText().trim()
        );
    }

    /**
     * Obtiene el {@link Stage} de la ventana actual y la cierra.
     */
    private void cerrarVentana() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
}
