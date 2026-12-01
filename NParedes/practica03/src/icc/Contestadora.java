import java.util.Scanner;

/**
 * Clase que simula el funcionamiento básico de una contestadora telefónica mediante un arreglo de objetos de tipo Mensaje
 * @author Noé Paredes Morales
 * @version 1.0
 * @see Mensaje
 */
public class Contestadora {

    // Atributos
    private Mensaje[] mensajes;
    private int[] ordenLlegada;
    private int turno;

    /**
     * Constructor por omisión. Crea una contestadora con capacidad para 10 mensajes
     */
    public Contestadora() {
        this(10);
    }

    /**
     * Constructor que crea una contestadora con la capacidad especificada. Si la capacidad es menor o igual a cero, se asigna para capacidad de 10 mensajes
     * @param capacidad Numero máximo de mensajes que puede almacenar
     */
    public Contestadora(int capacidad) {
        int tam = (capacidad > 0) ? capacidad : 10;
        this.mensajes = new Mensaje[tam];
        this.ordenLlegada = new int[tam];
        this.turno = 0;
    }

    /**
     * Agrega un mensaje en la primera casilla disponible (nula o ya escuchada). Si no hay espacio disponible, imprime un aviso en pantalla
     * @param mensaje Objeto de tipo Mensaje que se agregará a la contestadora
     */
    public void agregarMensaje(Mensaje mensaje) {
        boolean agregado = false;

        for (int i = 0; i < mensajes.length && !agregado; i++) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes [i] = mensaje;
                turno++;
                ordenLlegada[i] = turno;
                agregado = true;
            }
        }

        if (!agregado) {
            System.out.println("La contestadora está llena");
        }
    }

    /**
     * Muestra en pantalla el mensaje más reciente que no haya sido escuchado y lo marca como escuchado. Si no hay mensajes sin escuchar, lo indica.
     */
    public void escucharMensaje() {
        int indiceReciente = -1;
        int mayorTurno = -1;

        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                if (ordenLlegada[i] > mayorTurno) {
                    mayorTurno = ordenLlegada[i];
                    indiceReciente = i;
                }
            }
        }

        if (indiceReciente != -1) {
            System.out.println("Mensaje reciente: " + mensajes[indiceReciente].escuchar());
        } else {
            System.out.println("No hay mensajes sin escuchar");
        }
    }

    /**
     * Muestra en pantalla todos los mensajes no nulos que no hayan sido escuchados y los marca como escuchados. Al final indica cuántos mensajes se leyeron o si no hay mensajes.
     */
    public void escucharMensajes() {
        int contador = 0;

        for (int i = 0; i < mensajes.length; i ++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                contador ++;
                System.out.println("Mensaje " + contador + " : " + mensajes[i].escuchar());
            }
        }

        if (contador == 0) {
            System.out.println("No hay mensajes");
        } else {
            System.out.println(contador + " mensaje(s) escuchado(s)");
        }
    }

    /**
     * Método principal que muestra el menú interactivo de la contestadora
     * @param args Argumentos de la línea de comandos
     */
    public static void main(String[] pps) {
        Scanner in = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        int opcion = 0;

        do {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opción --> ");
            opcion = in.nextInt();
            in.nextLine();

            switch (opcion) {

            case 1:
                System.out.print("Introduce Mensaje --> ");
                String texto = in.nextLine();
                Mensaje nuevo = new Mensaje(texto);
                contestadora.agregarMensaje(nuevo);
                break;
            case 2:
                contestadora.escucharMensaje();
                break;
            case 3:
                contestadora.escucharMensajes();
                break;
            case 4:
                break;
            default:
                System.out.println("Opción no válida");
                break;
            }
        } while (opcion != 4);
    }
}

                
                
                
                                           

            
        
