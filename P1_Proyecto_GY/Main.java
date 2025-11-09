import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal del sistema
 */
public class Main {

    /**
     * @param args Argumentos del programa (no usados).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Coche coche1 = new Coche();
        Coche coche2 = new Coche();
        Motocicleta moto1 = new Motocicleta();

        System.out.println("=== SISTEMA DE ALQUILER DE VEHICULOS ===");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar vehiculos");
            System.out.println("2. Mostrar vehiculos registrados");
            System.out.println("3. Simular alquiler");
            System.out.println("4. Ver cantidad total de vehiculos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            int opcion;
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println(" Error: Ingrese un numero valido.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {
                case 1 -> registrarVehiculos(coche1, coche2, moto1, sc);
                case 2 -> mostrarVehiculos(coche1, coche2, moto1);
                case 3 -> simularAlquiler(coche1, coche2, moto1, sc);
                case 4 -> System.out.println("Total de vehiculos creados: " + Vehiculo.getContadorVehiculos());
                case 5 -> {
                    System.out.println(" Saliendo del sistema...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opcion no valida.");
            }
        }
    }

    /**
     * Registra dos coches y una motocicleta
     *
     * @param c1 Primer coche.
     * @param c2 Segundo coche.
     * @param m1 Motocicleta.
     * @param sc Scanner para leer los datos.
     */
    private static void registrarVehiculos(Coche c1, Coche c2, Motocicleta m1, Scanner sc) {
        System.out.println("\n=== Registro de Vehiculos ===");
        registrarCoche(c1, sc, "Primer coche");
        registrarCoche(c2, sc, "Segundo coche");
        registrarMoto(m1, sc, "Motocicleta");
    }

    /**
     * Registra un coche mediante setters validados
     *
     * @param coche   Coche a registrar
     * @param sc      Scanner
     * @param etiqueta Nombre del coche en pantalla
     */
    private static void registrarCoche(Coche coche, Scanner sc, String etiqueta) {
        System.out.println("\n→ " + etiqueta);
        while (true) {
            try {
                System.out.print("Placa: ");
                coche.setPlaca(sc.nextLine());

                System.out.print("Marca: ");
                coche.setMarca(sc.nextLine());

                System.out.print("Modelo: ");
                coche.setModelo(sc.nextLine());

                System.out.print("Precio por dia: ");
                coche.setPrecioDia(sc.nextDouble());
                sc.nextLine();

                System.out.print("Numero de puertas: ");
                coche.setNumPuertas(sc.nextInt());
                sc.nextLine();

                System.out.println(" Coche registrado correctamente.");
                break;
            } catch (DatosInvalidosException | InputMismatchException e) {
                System.out.println(" Error: " + e.getMessage() + " Intente nuevamente.");
                sc.nextLine();
            }
        }
    }

    /**
     * Registra una motocicleta mediante setters validados
     *
     * @param moto     Motocicleta a registrar
     * @param sc       Scanner
     * @param etiqueta Nombre de la moto
     */
    private static void registrarMoto(Motocicleta moto, Scanner sc, String etiqueta) {
        System.out.println("\n→ " + etiqueta);
        while (true) {
            try {
                System.out.print("Placa: ");
                moto.setPlaca(sc.nextLine());

                System.out.print("Marca: ");
                moto.setMarca(sc.nextLine());

                System.out.print("Modelo: ");
                moto.setModelo(sc.nextLine());

                System.out.print("Precio por dia: ");
                moto.setPrecioDia(sc.nextDouble());
                sc.nextLine();

                System.out.print("Cilindrada (cc): ");
                moto.setCilindrada(sc.nextInt());
                sc.nextLine();

                System.out.println(" Motocicleta registrada correctamente.");
                break;
            } catch (DatosInvalidosException | InputMismatchException e) {
                System.out.println(" Error: " + e.getMessage() + " Intente nuevamente.");
                sc.nextLine();
            }
        }
    }

    /**
     * Muestra los vehículos registrados.
     *
     * @param vehiculos Lista de vehículos a mostrar.
     */
    private static void mostrarVehiculos(Vehiculo... vehiculos) {
        System.out.println("\n=== Vehiculos Registrados ===");
        for (Vehiculo v : vehiculos) {
            System.out.println(v.mostrarInformacion());
        }
    }

    /**
     * Simula el alquiler de un vehiculo según su placa
     *
     * @param vehiculos Vehiculos registrados
     * @param sc        Scanner para entrada de datos
     */
    private static void simularAlquiler(Vehiculo[] vehiculos, Scanner sc) {
        System.out.print("\nIngrese la placa del vehiculo a alquilar: ");
        String placa = sc.nextLine();

        Vehiculo encontrado = null;
        for (Vehiculo v : vehiculos) {
            if (placa.equalsIgnoreCase(v.getPlaca())) {
                encontrado = v;
                break;
            }
        }

        if (encontrado == null) {
            System.out.println(" Vehiculo no encontrado.");
            return;
        }

        int dias = 0;
        while (true) {
            try {
                System.out.print("Ingrese numero de dias de alquiler: ");
                dias = sc.nextInt();
                sc.nextLine();
                if (dias <= 0)
                    throw new IllegalArgumentException("El numero de dias debe ser positivo.");
                break;
            } catch (InputMismatchException e) {
                System.out.println(" Error: Ingrese un numero valido.");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }

        double total = dias * encontrado.getPrecioDia();
        System.out.println(" Vehiculo alquilado: " + encontrado.getMarca() + " " + encontrado.getModelo());
        System.out.println("Total a pagar por " + dias + " dias: $" + total);
    }

    /**
     * Sobrecarga para simplificar el uso del metodo con tres vehiculos
     */
    private static void simularAlquiler(Vehiculo v1, Vehiculo v2, Vehiculo v3, Scanner sc) {
        Vehiculo[] lista = { v1, v2, v3 };
        simularAlquiler(lista, sc);
    }
}
