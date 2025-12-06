import java.util.Scanner;
import java.time.Year;

public class gestion_libros {

    private String identificador;
    private String autor;
    private boolean prestado;
    private int anioPublicacion;

    public gestion_libros(String identificador, String autor, int anioPublicacion) {
        this.identificador = identificador;
        this.autor = autor;
        this.prestado = false;
        this.anioPublicacion = anioPublicacion;
    }


    public void reservar() {
        if (!prestado) {
            prestado = true;
            System.out.println("El libro ha sido reservado correctamente.");
        } else {
            System.out.println("El libro ya está prestado.");
        }
    }


    public boolean esAptoParaPrestamo() {
        int anioActual = Year.now().getValue();
        int antiguedad = anioActual - anioPublicacion;
        return antiguedad <= 5;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("--- Gestión de Libros ---\n");

        System.out.print("Ingrese el identificador del libro: ");
        String id = sc.nextLine();

        System.out.print("Ingrese el nombre del autor: ");
        String autor = sc.nextLine();

        System.out.print("Ingrese el año de publicación: ");
        int anio = sc.nextInt();

        gestion_libros libro = new gestion_libros(id, autor, anio);

        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n--- Información del Libro ---");
            System.out.println("ID: " + id);
            System.out.println("Autor: " + autor);
            System.out.println("Año de publicación: " + anio);
            System.out.println("Estado: " + (libro.prestado ? "Prestado" : "Disponible"));


            System.out.println("\n--- Menú ---");
            System.out.println("1. Reservar libro");
            System.out.println("2. Ver aptitud para préstamo");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    libro.reservar();
                    break;

                case 2:
                    if (libro.esAptoParaPrestamo()) {
                        System.out.println("El libro es apto para préstamo .");
                    } else {
                        System.out.println("El libro NO es apto para préstamo .");
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }
}
