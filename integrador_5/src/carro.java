import java.util.Scanner;
import java.time.Year;

public class carro {

    private final String marca;
    private final int anioFabricacion;
    private final int velocidadMaxima;

    public carro(String marca, int anioFabricacion, int velocidadMaxima) {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.velocidadMaxima = velocidadMaxima;
    }


    public String encender() {
        int anioActual = Year.now().getValue();
        int antiguedad = anioActual - this.anioFabricacion;

        if (antiguedad > 25) {
            return "El vehículo no pudo encender. Es demasiado antiguo.";
        } else {
            return "El vehículo encendió correctamente.";
        }
    }

    public int calcularAntiguedad() {
        return Year.now().getValue() - this.anioFabricacion;
    }

    public String getMarca() {
        return marca;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String marca;
        int anioFab, velMax;
        int opcion = 0;

        System.out.println("Modulo: Gestion de Vehiculos");
        System.out.println("-------------------------------------");

        System.out.print("Ingrese la marca del vehículo: ");
        marca = scanner.nextLine();

        System.out.print("Ingrese el año de fabricación: ");
        anioFab = scanner.hasNextInt() ? scanner.nextInt() : Year.now().getValue();
        scanner.nextLine();

        System.out.print("Ingrese la velocidad máxima del vehículo: ");
        velMax = scanner.hasNextInt() ? scanner.nextInt() : 0;
        scanner.nextLine();

        carro vehiculo = new carro(marca, anioFab, velMax);

        while (opcion != 3) {

            System.out.println("\n--- Vehículo: " + vehiculo.getMarca() + " ---");
            System.out.println("Año de fabricación: " + vehiculo.getAnioFabricacion());
            System.out.println("Velocidad máxima: " + vehiculo.getVelocidadMaxima() + " km/h");

            System.out.println("\n--- Menú de Operaciones ---");
            System.out.println("1. Encender vehículo");
            System.out.println("2. Calcular antigüedad");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println(vehiculo.encender());
                        break;

                    case 2:
                        int antig = vehiculo.calcularAntiguedad();
                        System.out.println("La antigüedad del vehículo es: " + antig + " años.");
                        break;

                    case 3:
                        System.out.println("Saliendo del sistema.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } else {
                System.out.println("Entrada no válida.");
                scanner.nextLine();
                opcion = 0;
            }
        }

        scanner.close();
    }
}
