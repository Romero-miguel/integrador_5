import java.util.Scanner;

public class texto {


    private String cadenaActual;
    private String identificadorModulo;
    private final int longitudMaxima;


    public texto(String cadenaInicial, String idModulo, int longitudMaxima) {
        this.cadenaActual = cadenaInicial;
        this.identificadorModulo = idModulo;
        this.longitudMaxima = longitudMaxima;
    }


    public String agregarPrefijo(String prefijo) {
        return prefijo + this.cadenaActual;
    }


    public int contarEspacios() {
        int contador = 0;
        for (int i = 0; i < cadenaActual.length(); i++) {
            if (cadenaActual.charAt(i) == ' ') {
                contador++;
            }
        }
        return contador;
    }


    public boolean cambiarCadena(String nuevaCadena) {
        if (nuevaCadena.length() <= longitudMaxima) {
            this.cadenaActual = nuevaCadena;
            return true;
        } else {
            return false;
        }
    }

    public String getIdentificadorModulo() {
        return identificadorModulo;
    }

    public String getCadenaActual() {
        return cadenaActual;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Modulo: Gestión de Cadenas ===");
        System.out.print("Ingrese el identificador del módulo: ");
        String id = sc.nextLine();

        System.out.print("Ingrese la cadena inicial: ");
        String inicial = sc.nextLine();

        System.out.print("Ingrese la longitud máxima permitida: ");
        int max = sc.nextInt();
        sc.nextLine();

        texto modulo = new texto(inicial, id, max);

        System.out.println("\n--- Datos Iniciales ---");
        System.out.println("Identificador del módulo: " + modulo.getIdentificadorModulo());
        System.out.println("Cadena actual: " + modulo.getCadenaActual());
        System.out.println("Espacios en la cadena: " + modulo.contarEspacios());

        String prefijo = "[TEST] ";
        System.out.println("\nCadena con prefijo '" + prefijo + "':");
        System.out.println(modulo.agregarPrefijo(prefijo));


        System.out.print("\nIngrese una nueva cadena: ");
        String nueva = sc.nextLine();

        if (modulo.cambiarCadena(nueva)) {
            System.out.println("Cadena actualizada: " + modulo.getCadenaActual());
            System.out.println("Espacios ahora: " + modulo.contarEspacios());
        } else {
            System.out.println("ERROR: La cadena supera la longitud máxima permitida.");
        }

        sc.close();
    }
}
