package daw.code.models;

/**
 * Modelo que representa un género de videojuegos.
 * <p>
 * Sirve como catálogo de géneros disponibles en el sistema
 * para clasificar los videojuegos de la colección.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class Genero {

    /** Identificador único del género. */
    private int id;

    /** Nombre del género (ej: Acción, RPG, Estrategia). */
    private String nombre;

    /**
     * Constructor completo del género.
     *
     * @param id     identificador único
     * @param nombre nombre del género
     */
    public Genero(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    /**
     * Obtiene el identificador del género.
     * @return el id del género
     */
    public int getId() { return id; }

    /**
     * Obtiene el nombre del género.
     * @return el nombre del género
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el identificador del género.
     * @param id el nuevo id
     */
    public void setId(int id) { this.id = id; }

    /**
     * Establece el nombre del género.
     * @param nombre el nuevo nombre
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Devuelve el nombre del género como representación de texto.
     * Útil para su uso directo en ComboBox de JavaFX.
     *
     * @return el nombre del género
     */
    @Override
    public String toString() {
        return nombre;
    }
}
