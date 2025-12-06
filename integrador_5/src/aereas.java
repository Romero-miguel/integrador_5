import java.util.Scanner;

public class aereas {

    private final String codigo;
    private final int capacidad;
    private int reservados;

    public aereas(String cod, int cap) {
        this.codigo = cod;
        this.capacidad = cap;
        this.reservados = 94;
    }

    public boolean hacer_reserva(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        if (this.reservados + cantidad <= this.capacidad) {
            this.reservados += cantidad;
            return true;
        }
        return false;
    }

    public double obtener_ocupacion() {
        return ((double) this.reservados / this.capacidad) * 100.0;
    }

    public String obtener_codigo() {
        return codigo;
    }

    public int obtener_capacidad() {
        return capacidad;
    }

    public int obtener_reservados() {
        return reservados;
    }

    public static void main(String[] args) {
        aereas vuelo = new aereas("LA500", 120);
        Scanner scanner = new Scanner(System.in);
        int cantidad = 0;

        System.out.println("sistema de reservas aereas: vuelo " + vuelo.obtener_codigo());
        System.out.println("-------------------------------------");
        System.out.println("capacidad total: " + vuelo.obtener_capacidad());
        System.out.println("asientos reservados: " + vuelo.obtener_reservados());
        System.out.printf("ocupacion actual: %.2f%%\n", vuelo.obtener_ocupacion());
        System.out.println("-------------------------------------");

        System.out.print("ingrese la cantidad de asientos que desea reservar: ");

        if (scanner.hasNextInt()) {
            cantidad = scanner.nextInt();

            if (cantidad > 0) {
                if (vuelo.hacer_reserva(cantidad)) {
                    System.out.println("\nreserva realizada correctamente.");
                } else {
                    int disponibles = vuelo.obtener_capacidad() - vuelo.obtener_reservados();
                    System.out.println("\nreserva no realizada. capacidad insuficiente.");
                    System.out.println("asientos disponibles: " + disponibles);
                }
            } else {
                System.out.println("la cantidad debe ser mayor que cero.");
            }
        } else {
            System.out.println("entrada no valida. debe ingresar un numero entero.");
        }

        scanner.close();

        System.out.println("\n--- estado final del vuelo ---");
        System.out.println("asientos reservados: " + vuelo.obtener_reservados() + " / " + vuelo.obtener_capacidad());
        System.out.printf("ocupacion final: %.2f%%\n", vuelo.obtener_ocupacion());
    }
}
