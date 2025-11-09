/*
 * Clase padre que representa un vehículo
 */
public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;
    private static int contadorVehiculos = 0;

    /**
     * Constructor por defecto
     */
    public Vehiculo() {
        contadorVehiculos++;
    }

    /**
     * Constructor parametrizado.
     *
     * @param placa     Placa del vehículo
     * @param marca     Marca del vehículo
     * @param modelo    Modelo del vehículo
     * @param precioDia Precio por día de alquiler
     */
    public Vehiculo(String placa, String marca, String modelo, double precioDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.precioDia = precioDia;
        contadorVehiculos++;
    }

    /**
     * @return la placa del vehículo
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * Asigna la placa del vehiculo
     *
     * @param placa Placa no vacia
     * @throws DatosInvalidosException Si la placa está vacía o nula
     */
    public void setPlaca(String placa) throws DatosInvalidosException {
        if (placa == null || placa.isEmpty()) {
            throw new DatosInvalidosException("La placa no puede estar vacia.");
        }
        this.placa = placa;
    }

    /**
     * @return la marca del vehiculo
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Asigna la marca del vehiculo
     *
     * @param marca Marca no vacia
     * @throws DatosInvalidosException Si la marca está vacia o nula
     */
    public void setMarca(String marca) throws DatosInvalidosException {
        if (marca == null || marca.isEmpty()) {
            throw new DatosInvalidosException("La marca no puede estar vacia.");
        }
        this.marca = marca;
    }

    /**
     * @return el modelo del vehiculo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Asigna el modelo del vehiculo
     *
     * @param modelo Modelo no vacio
     * @throws DatosInvalidosException Si el modelo esta vacio o nulo
     */
    public void setModelo(String modelo) throws DatosInvalidosException {
        if (modelo == null || modelo.isEmpty()) {
            throw new DatosInvalidosException("El modelo no puede estar vacio.");
        }
        this.modelo = modelo;
    }

    /**
     * @return el precio por dia de alquiler
     */
    public double getPrecioDia() {
        return precioDia;
    }

    /**
     * Asigna el precio por dia del vehiculo
     *
     * @param precioDia Precio mayor que cero.
     * @throws DatosInvalidosException Si el precio es menor o igual a 0
     */
    public void setPrecioDia(double precioDia) throws DatosInvalidosException {
        if (precioDia <= 0) {
            throw new DatosInvalidosException("El precio por dia debe ser mayor que 0.");
        }
        this.precioDia = precioDia;
    }

    /**
     * @return el total de vehiculos creados
     */
    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }

    /**
     * Muestra toda la información del vehículo.
     *
     * @return Texto con los datos del vehiculo.
     */
    public String mostrarInformacion() {
        return "Placa: " + placa + " | Marca: " + marca + " | Modelo: " + modelo + " | Precio/Día: $" + precioDia;
    }
}
