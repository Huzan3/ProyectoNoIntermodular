package daw.code.models;

/**
 * Modelo que representa una sesión o partida de un videojuego.
 * <p>
 * Registra cuándo se jugó, cuánto tiempo duró la sesión
 * y permite añadir notas personales sobre la partida.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class Partida {

    /** Identificador único de la partida. */
    private int id;

    /** Identificador del videojuego al que pertenece esta partida. */
    private int videojuegoId;

    /** Título del videojuego (campo calculado para visualización). */
    private String videojuegoTitulo;

    /** Fecha en la que se realizó la partida (formato yyyy-MM-dd). */
    private String fecha;

    /** Duración de la partida en horas. */
    private double duracionHoras;

    /** Notas o comentarios sobre la sesión de juego. */
    private String notas;

    /**
     * Constructor completo de una partida.
     *
     * @param id               identificador único
     * @param videojuegoId     id del videojuego asociado
     * @param videojuegoTitulo título del videojuego (para mostrar)
     * @param fecha            fecha de la partida (yyyy-MM-dd)
     * @param duracionHoras    duración en horas
     * @param notas            notas de la sesión
     */
    public Partida(int id, int videojuegoId, String videojuegoTitulo,
                   String fecha, double duracionHoras, String notas) {
        this.id = id;
        this.videojuegoId = videojuegoId;
        this.videojuegoTitulo = videojuegoTitulo;
        this.fecha = fecha;
        this.duracionHoras = duracionHoras;
        this.notas = notas;
    }

    /** Constructor vacío. */
    public Partida() {}

    // ======================== GETTERS ========================

    /** @return el id de la partida */
    public int getId() { return id; }

    /** @return el id del videojuego */
    public int getVideojuegoId() { return videojuegoId; }

    /** @return el título del videojuego */
    public String getVideojuegoTitulo() { return videojuegoTitulo; }

    /** @return la fecha de la partida */
    public String getFecha() { return fecha; }

    /** @return la duración en horas */
    public double getDuracionHoras() { return duracionHoras; }

    /** @return las notas de la sesión */
    public String getNotas() { return notas; }

    // ======================== SETTERS ========================

    /** @param id el nuevo id */
    public void setId(int id) { this.id = id; }

    /** @param videojuegoId el nuevo id del videojuego */
    public void setVideojuegoId(int videojuegoId) { this.videojuegoId = videojuegoId; }

    /** @param videojuegoTitulo el nuevo título */
    public void setVideojuegoTitulo(String videojuegoTitulo) { this.videojuegoTitulo = videojuegoTitulo; }

    /** @param fecha la nueva fecha */
    public void setFecha(String fecha) { this.fecha = fecha; }

    /** @param duracionHoras la nueva duración */
    public void setDuracionHoras(double duracionHoras) { this.duracionHoras = duracionHoras; }

    /** @param notas las nuevas notas */
    public void setNotas(String notas) { this.notas = notas; }

    /**
     * Representación de texto de la partida.
     * @return cadena con fecha y duración
     */
    @Override
    public String toString() {
        return fecha + " - " + duracionHoras + "h";
    }
}
