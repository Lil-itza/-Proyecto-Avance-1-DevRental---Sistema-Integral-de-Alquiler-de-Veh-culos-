/**
 * Clase que representa una motocicleta, hija de Vehiculo.
 */
public class Motocicleta extends Vehiculo {
    private int cilindrada;

    /**
     * Constructor por defecto.
     */
    public Motocicleta() {
        super();
    }

    /**
     * Constructor parametrizado.
     *
     * @param placa      Placa de la moto
     * @param marca      Marca de la moto
     * @param modelo     Modelo de la moto
     * @param precioDia  Precio por dia
     * @param cilindrada Cilindrada en cc
     */
    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) {
        super(placa, marca, modelo, precioDia);
        this.cilindrada = cilindrada;
    }

    /**
     * @return cilindrada de la motocicleta
     */
    public int getCilindrada() {
        return cilindrada;
    }

    /**
     * Asigna la cilindrada de la moto
     *
     * @param cilindrada Valor mayor que 0
     * @throws DatosInvalidosException Si la cilindrada es menor o igual a 0
     */
    public void setCilindrada(int cilindrada) throws DatosInvalidosException {
        if (cilindrada <= 0) {
            throw new DatosInvalidosException("La cilindrada debe ser mayor que 0.");
        }
        this.cilindrada = cilindrada;
    }

    /**
     * @return Informacion completa de la motocicleta
     */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Cilindrada: " + cilindrada + "cc";
    }
}
