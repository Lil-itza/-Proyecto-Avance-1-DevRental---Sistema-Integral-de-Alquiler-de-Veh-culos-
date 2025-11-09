/**
 * Clase que representa un coche, hija de Vehiculo
 */
public class Coche extends Vehiculo {
    private int numPuertas;

    /*
     * Constructor por defecto.
     */
    public Coche() {
        super();
    }

    /**
     * Constructor parametrizado.
     *
     * @param placa      Placa del coche
     * @param marca      Marca del coche
     * @param modelo     Modelo del coche
     * @param precioDia  Precio por dia
     * @param numPuertas Número de puertas
     */
    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) {
        super(placa, marca, modelo, precioDia);
        this.numPuertas = numPuertas;
    }

    /**
     * @return numero de puertas del coche
     */
    public int getNumPuertas() {
        return numPuertas;
    }

    /**
     * Asigna el numero de puertas del coche
     *
     * @param numPuertas Valor mayor que 0
     * @throws DatosInvalidosException Si el numero es menor o igual a 0
     */
    public void setNumPuertas(int numPuertas) throws DatosInvalidosException {
        if (numPuertas <= 0) {
            throw new DatosInvalidosException("El numero de puertas debe ser mayor que 0.");
        }
        this.numPuertas = numPuertas;
    }

    /**
     * @return Informacion del coche con todos sus datos
     */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Puertas: " + numPuertas;
    }
}
