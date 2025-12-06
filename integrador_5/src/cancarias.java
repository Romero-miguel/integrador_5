import java.util.Scanner;

public class cancarias {

    private final String numeroCuenta;
    private final String nombreTitular;
    private double saldoActual;

    public cancarias(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = titular;
        this.saldoActual = saldoInicial;
    }

    public void realizarDeposito(double cantidad) {
        if (cantidad > 0) {
            this.saldoActual += cantidad;
            System.out.println("Depósito realizado: $" + String.format("%.2f", cantidad) +
                    ". Saldo actual: $" + String.format("%.2f", this.saldoActual));
        } else {
            System.out.println("La cantidad debe ser positiva.");
        }
    }

    public boolean simularRetiro(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser positiva.");
            return false;
        }

        if (cantidad <= this.saldoActual) {
            this.saldoActual -= cantidad;
            System.out.println("Retiro realizado: $" + String.format("%.2f", cantidad) +
                    ". Nuevo saldo: $" + String.format("%.2f", this.saldoActual));
            return true;
        } else {
            System.out.println("Fondos insuficientes. Saldo actual: $" +
                    String.format("%.2f", this.saldoActual));
            return false;
        }
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double cantidad;
        int opcion = 0;


        cancarias cuenta = new cancarias(
                "5889524452",
                "Miguel Romero",
                25417.00
        );

        System.out.println("Sistema de Cuentas Bancarias");
        System.out.println("-----------------------------");

        while (opcion != 3) {

            System.out.println("\n--- Datos de la Cuenta ---");
            System.out.println("Cuenta: " + cuenta.getNumeroCuenta() +
                    " | Titular: " + cuenta.getNombreTitular() +
                    " | Saldo: $" + String.format("%.2f", cuenta.getSaldoActual()));

            System.out.println("\nMenu de Opciones");
            System.out.println("1. Realizar depósito");
            System.out.println("2. Realizar retiro");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.print("Cantidad a depositar: $");
                        if (scanner.hasNextDouble()) {
                            cantidad = scanner.nextDouble();
                            cuenta.realizarDeposito(cantidad);
                        } else {
                            System.out.println("Entrada no válida.");
                        }
                        scanner.nextLine();
                        break;

                    case 2:
                        System.out.print("Cantidad a retirar: $");
                        if (scanner.hasNextDouble()) {
                            cantidad = scanner.nextDouble();
                            cuenta.simularRetiro(cantidad);
                        } else {
                            System.out.println("Entrada no válida.");
                        }
                        scanner.nextLine();
                        break;

                    case 3:
                        System.out.println("Programa finalizado.");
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

