import java.util.Scanner;

public class empleados {

    private String claveEmpleado;
    private double salarioMensual;
    private double porcentajeRetencion;

    public empleados(String claveEmpleado, double salarioMensual, double porcentajeRetencion) {
        this.claveEmpleado = claveEmpleado;
        this.salarioMensual = salarioMensual;
        this.porcentajeRetencion = porcentajeRetencion;
    }


    public double calcularSalarioNeto() {
        double impuestos = salarioMensual * porcentajeRetencion;
        return salarioMensual - impuestos;
    }


    public void aplicarAumento(double montoAumento) {
        if (montoAumento > 0) {
            salarioMensual += montoAumento;
        }
    }

    public String getClaveEmpleado() {
        return claveEmpleado;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public double getPorcentajeRetencion() {
        return porcentajeRetencion;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Modulo: Control de Empleados ---");

        
        System.out.print("Ingrese la clave del empleado: ");
        String clave = scanner.nextLine();

        System.out.print("Ingrese el salario mensual: ");
        double salario = scanner.nextDouble();

        System.out.print("Ingrese el porcentaje de retención de impuestos (ejemplo: 0.15): ");
        double retencion = scanner.nextDouble();

        empleados emp = new empleados(clave, salario, retencion);

        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n--- Menu de Operaciones ---");
            System.out.println("1. Calcular salario neto");
            System.out.println("2. Aplicar aumento");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Salario Neto: $%.2f\n", emp.calcularSalarioNeto());
                    break;

                case 2:
                    System.out.print("Ingrese el monto a aumentar: ");
                    double aumento = scanner.nextDouble();
                    emp.aplicarAumento(aumento);
                    System.out.println("Aumento aplicado. Nuevo salario bruto: $" + emp.getSalarioMensual());
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
    }
}
