/**
 * Biblioteca.
 *
 * @author Ismael Ruiz Moreno
 * @version 1.0
 * @since 1.0
 */
public class Biblioteca {

    /** Nombre de la biblioteca. */
    private String nombre;

    /** Ciudad donde se encuentra la biblioteca. */
    private String ciudad;

    /** Capacidad máxima de libros. */
    private int capacidad;

    /** Número de libros que hay actualmente. */
    private int librosActuales;

    /**
     * Crea una biblioteca con su nombre, ciudad y capacidad máxima.
     *
     * @param nombre nombre de la biblioteca
     * @param ciudad ciudad donde está ubicada
     * @param capacidad número máximo de libros que puede tener
     */
    public Biblioteca(String nombre, String ciudad, int capacidad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
        this.librosActuales = 0;
    }

    /**
     * Añade libros a la biblioteca si hay espacio suficiente.
     *
     * @param cantidad cantidad de libros a agregar
     * @return true si se agregan correctamente, false si no es posible
     */
    public boolean agregarLibro(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        if (librosActuales + cantidad > capacidad) {
            return false;
        }
        librosActuales += cantidad;
        return true;
    }

    /**
     * Retira libros de la biblioteca si la cantidad es válida.
     *
     * @param cantidad cantidad de libros a retirar
     * @return true si se retiran correctamente, false si no es posible
     */
    public boolean retirarLibro(int cantidad) {
        if (cantidad <= 0 || cantidad > librosActuales) {
            return false;
        }
        librosActuales -= cantidad;
        return true;
    }

    /**
     * Calcula cuántos libros más caben en la biblioteca.
     *
     * @return espacio disponible para libros
     */
    public int getEspacioDisponible() {
        return capacidad - librosActuales;
    }

    /**
     * Calcula el porcentaje de ocupación de la biblioteca.
     *
     * @return porcentaje de ocupación
     */
    public double getPorcentajeOcupacion() {
        if (capacidad == 0) return 0.0;
        return (librosActuales * 100.0) / capacidad;
    }

    /**
     * Revisa si la biblioteca está llena.
     *
     * @return true si está llena, false si aún tiene espacio
     */
    public boolean estaLlena() {
        return librosActuales >= capacidad;
    }

    /**
     * Nombre.
     *
     * @return nombre
     */
    public String getNombre(){
        return nombre;
    }

    /**
     * Ciudad.
     *
     * @return ciudad
     */
    public String getCiudad(){
        return ciudad;
    }

    /**
     * Capacidad.
     *
     * @return capacidad
     */
    public int getCapacidad(){
        return capacidad;
    }

    /**
     * Libros actuales.
     *
     * @return libros actuales
     */
    public int getLibrosActuales(){
        return librosActuales;
    }

    /**
     * Texto.
     *
     * @return información de la biblioteca
     */
    @Override
    public String toString() {
        return nombre + " (" + ciudad + ") - " + librosActuales + "/" + capacidad + " libros";
    }
}