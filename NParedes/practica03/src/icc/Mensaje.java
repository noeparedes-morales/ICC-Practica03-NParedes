/**
 * Clase que modela un mensaje telefónico para una contestadora
 * @author Noé Paredes Morales
 * @version 1.0
 */

public class Mensaje {

    // Atributos
    private String contenido;
    private boolean escuchado;

    /**
     * Constructor por omisión. Crea un mensaje vacío sin escuchar
     */
    public Mensaje() {
        this("");
    }

    /**
     * Constructor que crea un mensaje con el contenido indicado y lo marca como no escuchado
     * @param contenido Cadena con el cuerpo del mensaje
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Constructor de copia. Crea un nuevo mensaje a partir de otro
     * @param m Mensaje que se copiará
     */
    public Mensaje(Mensaje m) {
        this.contenido = m.contenido;
        this.escuchado = m.escuchado;
    }

    /**
     * Método de acceso para obtener el contenido del mensaje
     * @return Cadena con el contenido del mensaje
     */
    public String obtenerContenido() {
        return contenido;
    }

    /**
     * Método de acceso para cambiar el contenido del mensaje
     * @return true si el mensaje ya fue escuchado, false en caso contrario
     */
    public boolean obtenerEscuchado() {
        return escuchado;
    }

    /**
     * Método modificador para cambiar el contenido del mensaje
     * @param contenido Nuevo contenido del mensaje
     */
    public void asignarContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Método modificador para cambiar el estado de escuchado del mensaje
     * @param escuchado Nuevo estado booleano del mensaje
     */
    public void asignarEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Devuelve el cuerpo del mensaje y cambia su estado a escuchado (true)
     * @return Cadena con el contenido del mensaje
     */
    public String escuchar() {
        this.escuchado = true;
        return this.contenido;
    }

    /**
     * Verifica si el mensaje ya fue escuchado
     * @return true si el mensaje fue escuchado, false en caso contrario
     */
    public boolean fueEscuchado() {
        return this.escuchado;
    }
}
