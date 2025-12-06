import java.util.Scanner;

public class tareas {

    public enum Prioridad {
        BAJA, MEDIA, ALTA
    }

    private String descripcion;
    private Prioridad prioridad;
    private boolean completada;

    public tareas(String descripcion, Prioridad prioridad, boolean completada) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public void marcarComoCompletada() {
        if (!this.completada) {
            this.completada = true;
        }
    }

    public boolean esUrgente() {
        return this.prioridad == Prioridad.ALTA && !this.completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int indice = -1;


        tareas[] listaTareas = {
                new tareas("Resolver ejercicios de álgebra lineal", Prioridad.ALTA, false),
                new tareas("Estudiar propiedades de funciones", Prioridad.MEDIA, false),
                new tareas("Hacer práctica de límites y continuidad", Prioridad.ALTA, false),
                new tareas("Revisar conceptos de fracciones", Prioridad.BAJA, true),
                new tareas("Completar ejercicios de trigonometría", Prioridad.MEDIA, true)
        };

        System.out.println("Modulo: Gestion de Tareas de Matemáticas");
        System.out.println("----------------------------------------");

        System.out.println("Tareas disponibles:");
        for (int i = 0; i < listaTareas.length; i++) {
            System.out.println((i + 1) + ". " + listaTareas[i].getDescripcion());
        }

        while (indice != 0) {
            System.out.print("\nSeleccione el numero de la tarea (1-" + listaTareas.length + ") o ingrese 0 para salir: ");

            if (scanner.hasNextInt()) {
                indice = scanner.nextInt();

                if (indice >= 1 && indice <= listaTareas.length) {
                    tareas tareaSeleccionada = listaTareas[indice - 1];

                    System.out.println("\nDetalles de la tarea " + indice);
                    System.out.println("Descripcion: " + tareaSeleccionada.getDescripcion());
                    System.out.println("Prioridad: " + tareaSeleccionada.getPrioridad());
                    System.out.println("Completada: " + (tareaSeleccionada.isCompletada() ? "Si" : "No"));
                    System.out.println("Urgente: " + (tareaSeleccionada.esUrgente() ? "Si" : "No"));

                } else if (indice != 0) {
                    System.out.println("Numero de tarea no valido.");
                }
            } else {
                System.out.println("Entrada no valida. Ingrese un numero.");
                scanner.next();
                indice = -1;
            }
        }

        System.out.println("Saliendo del sistema.");
        scanner.close();
    }
}
