import java.util.Scanner;

public class geometria {

    private double base;
    private double altura;
    private final String etiquetaID;

    public geometria(double base, double altura, String id) {
        this.base = base;
        this.altura = altura;
        this.etiquetaID = id;
    }


    public double obtenerArea() {
        return this.base * this.altura;
    }


    public double obtenerPerimetro() {
        return 2 * (this.base + this.altura);
    }

    // Getters
    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    public String getEtiquetaID() {
        return etiquetaID;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String id;
        double base;
        double altura;

        System.out.println(" Sistema de Cálculo Geométrico (Rectángulo)");
        System.out.println("============================================");

        System.out.print("Identificador del rectángulo: ");
        id = scanner.nextLine();

        System.out.print("Introduce la medida de la base: ");
        if (scanner.hasNextDouble()) {
            base = scanner.nextDouble();
        } else {
            System.out.println("Entrada incorrecta. Base asignada por defecto: 5.0");
            base = 5.0;
        }

        System.out.print("Introduce la medida de la altura: ");
        if (scanner.hasNextDouble()) {
            altura = scanner.nextDouble();
        } else {
            System.out.println("Entrada incorrecta. Altura asignada por defecto: 3.0");
            altura = 3.0;
        }

        scanner.close();


        geometria figura = new geometria(base, altura, id);

        System.out.println("\n--- Datos del Rectángulo [" + figura.getEtiquetaID() + "] ---");
        System.out.println("Base ingresada: " + figura.getBase());
        System.out.println("Altura ingresada: " + figura.getAltura());

        double area = figura.obtenerArea();
        System.out.println("Resultado del área: " + String.format("%.2f", area));

        double perimetro = figura.obtenerPerimetro();
        System.out.println("Resultado del perímetro: " + String.format("%.2f", perimetro));
    }
}
