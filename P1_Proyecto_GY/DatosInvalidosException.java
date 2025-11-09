/**
 * Excepción personalizada para manejar datos invalidos
 */
public class DatosInvalidosException extends Exception {

    /**
     * Constructor que recibe un mensaje descriptivo del error
     *
     * @param mensaje Mensaje que explica la causa del error
     */
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
