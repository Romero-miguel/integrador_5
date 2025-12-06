import java.time.LocalDate;
import java.util.Scanner;

public class clima {

    private static final double limite_extremo_c = 40.0;

    private double temperatura;
    private String unidad;
    private final LocalDate fecha;

    public clima(double valor, String unidad, LocalDate fecha) {
        this.temperatura = valor;
        this.unidad = unidad.toUpperCase();
        this.fecha = fecha;
    }

    public void cambiar_unidad() {
        if (this.unidad.equals("C")) {
            this.temperatura = (this.temperatura * 9.0 / 5.0) + 32.0;
            this.unidad = "F";
        } else if (this.unidad.equals("F")) {
            this.temperatura = (this.temperatura - 32.0) * 5.0 / 9.0;
            this.unidad = "C";
        }
    }

    public boolean es_extrema() {
        double valor_c = this.temperatura;

        if (this.unidad.equals("F")) {
            valor_c = (this.temperatura - 32.0) * 5.0 / 9.0;
        }

        return valor_c > limite_extremo_c;
    }

    public double obtener_temperatura() {
        return temperatura;
    }

    public String obtener_unidad() {
        return unidad;
    }

    public LocalDate obtener_fecha() {
        return fecha;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double valor;
        String unidad;

        System.out.println("Módulo: Clima - Registro de Temperatura");

        System.out.print("Ingrese el valor de la temperatura: ");
        if (scanner.hasNextDouble()) {
            valor = scanner.nextDouble();
            scanner.nextLine();
        } else {
            System.out.println("Entrada no válida. Se utilizará 25.0 como valor predeterminado.");
            valor = 25.0;
            scanner.nextLine();
        }

        System.out.print("Ingrese la unidad (C para Celsius o F para Fahrenheit): ");
        unidad = scanner.nextLine().trim().toUpperCase();
        if (!unidad.equals("C") && !unidad.equals("F")) {
            System.out.println("Unidad no válida. Se utilizará C por defecto.");
            unidad = "C";
        }

        clima registro = new clima(valor, unidad, LocalDate.now());

        System.out.println("\n--- Registro Inicial (" + registro.obtener_fecha() + ") ---");
        System.out.printf("Temperatura registrada: %.2f %s\n", registro.obtener_temperatura(), registro.obtener_unidad());
        System.out.println("¿Es una temperatura extrema?: " + (registro.es_extrema() ? "Sí" : "No"));

        System.out.println("\n--- Conversión de Unidad ---");
        registro.cambiar_unidad();
        System.out.printf("Nueva temperatura: %.2f %s\n", registro.obtener_temperatura(), registro.obtener_unidad());
        System.out.println("¿Es una temperatura extrema?: " + (registro.es_extrema() ? "Sí" : "No"));

        scanner.close();
    }
}
