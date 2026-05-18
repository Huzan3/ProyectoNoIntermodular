package daw.code.models;

/**
 * Modelo que representa un videojuego en el sistema de gestión.
 * <p>
 * Contiene toda la información relevante de un videojuego:
 * título, desarrollador, año, género, plataforma, estado de juego,
 * puntuación personal, horas jugadas y descripción.
 * </p>
 *
 * @author Hugo Rodriguez
 * @version 1.0
 */
public class Videojuego {

    /** Identificador único del videojuego en la base de datos. */
    private int id;

    /** Título del videojuego. */
    private String titulo;

    /** Nombre del estudio o empresa desarrolladora. */
    private String desarrollador;

    /** Año de lanzamiento del videojuego. */
    private int anioLanzamiento;

    /** Identificador del género asociado. */
    private int generoId;

    /** Nombre del género (campo calculado para visualización). */
    private String generoNombre;

    /** Plataforma en la que se juega (PC, PS5, Xbox, etc.). */
    private String plataforma;

    /**
     * Estado actual del videojuego en la colección del usuario.
     * Valores posibles: "Por jugar", "En progreso", "Completado", "Abandonado".
     */
    private String estado;

    /** Puntuación personal del usuario (0-10). */
    private int puntuacion;

    /** Total de horas jugadas registradas. */
    private double horasJugadas;

    /** Descripción o notas personales sobre el videojuego. */
    private String descripcion;

    /**
     * Constructor completo para crear un videojuego con todos sus atributos.
     *
     * @param id              identificador único
     * @param titulo          título del videojuego
     * @param desarrollador   nombre del desarrollador
     * @param anioLanzamiento año de lanzamiento
     * @param generoId        id del género asociado
     * @param generoNombre    nombre del género
     * @param plataforma      plataforma del juego
     * @param estado          estado en la colección
     * @param puntuacion      puntuación personal (0-10)
     * @param horasJugadas    horas totales jugadas
     * @param descripcion     descripción o notas
     */
    public Videojuego(int id, String titulo, String desarrollador, int anioLanzamiento,
                      int generoId, String generoNombre, String plataforma, String estado,
                      int puntuacion, double horasJugadas, String descripcion) {
        this.id = id;
        this.titulo = titulo;
        this.desarrollador = desarrollador;
        this.anioLanzamiento = anioLanzamiento;
        this.generoId = generoId;
        this.generoNombre = generoNombre;
        this.plataforma = plataforma;
        this.estado = estado;
        this.puntuacion = puntuacion;
        this.horasJugadas = horasJugadas;
        this.descripcion = descripcion;
    }

    /**
     * Constructor vacío para uso con setters.
     */
    public Videojuego() {}

    // ======================== GETTERS ========================

    /**
     * Obtiene el identificador único del videojuego.
     * @return el id del videojuego
     */
    public int getId() { return id; }

    /**
     * Obtiene el título del videojuego.
     * @return el título
     */
    public String getTitulo() { return titulo; }

    /**
     * Obtiene el nombre del desarrollador.
     * @return el desarrollador
     */
    public String getDesarrollador() { return desarrollador; }

    /**
     * Obtiene el año de lanzamiento.
     * @return el año de lanzamiento
     */
    public int getAnioLanzamiento() { return anioLanzamiento; }

    /**
     * Obtiene el identificador del género.
     * @return el id del género
     */
    public int getGeneroId() { return generoId; }

    /**
     * Obtiene el nombre del género para visualización.
     * @return el nombre del género
     */
    public String getGeneroNombre() { return generoNombre; }

    /**
     * Obtiene la plataforma del videojuego.
     * @return la plataforma
     */
    public String getPlataforma() { return plataforma; }

    /**
     * Obtiene el estado actual en la colección del usuario.
     * @return el estado del videojuego
     */
    public String getEstado() { return estado; }

    /**
     * Obtiene la puntuación personal del usuario.
     * @return la puntuación (0-10)
     */
    public int getPuntuacion() { return puntuacion; }

    /**
     * Obtiene el total de horas jugadas.
     * @return las horas jugadas
     */
    public double getHorasJugadas() { return horasJugadas; }

    /**
     * Obtiene la descripción o notas del videojuego.
     * @return la descripción
     */
    public String getDescripcion() { return descripcion; }

    // ======================== SETTERS ========================

    /** @param id el nuevo identificador */
    public void setId(int id) { this.id = id; }

    /** @param titulo el nuevo título */
    public void setTitulo(String titulo) { this.titulo = titulo; }

    /** @param desarrollador el nuevo desarrollador */
    public void setDesarrollador(String desarrollador) { this.desarrollador = desarrollador; }

    /** @param anioLanzamiento el nuevo año de lanzamiento */
    public void setAnioLanzamiento(int anioLanzamiento) { this.anioLanzamiento = anioLanzamiento; }

    /** @param generoId el nuevo id de género */
    public void setGeneroId(int generoId) { this.generoId = generoId; }

    /** @param generoNombre el nuevo nombre de género */
    public void setGeneroNombre(String generoNombre) { this.generoNombre = generoNombre; }

    /** @param plataforma la nueva plataforma */
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    /** @param estado el nuevo estado */
    public void setEstado(String estado) { this.estado = estado; }

    /** @param puntuacion la nueva puntuación */
    public void setPuntuacion(int puntuacion) { this.puntuacion = puntuacion; }

    /** @param horasJugadas las nuevas horas jugadas */
    public void setHorasJugadas(double horasJugadas) { this.horasJugadas = horasJugadas; }

    /** @param descripcion la nueva descripción */
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /**
     * Devuelve una representación en texto del videojuego.
     * @return cadena con el título y desarrollador
     */
    @Override
    public String toString() {
        return titulo + " (" + desarrollador + ", " + anioLanzamiento + ")";
    }
}
