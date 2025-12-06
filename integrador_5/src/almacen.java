import java.util.Scanner;

public class almacen {

    private final String referenciaAlmacen;
    private int cantidadStock;
    private double precioUnitario;

    public almacen(String referencia, int stock, double precio) {
        this.referenciaAlmacen = referencia;
        this.cantidadStock = stock;
        this.precioUnitario = precio;
    }

    public void incrementarStock(int cantidadEntrada) {
        if (cantidadEntrada > 0) {
            this.cantidadStock += cantidadEntrada;
            System.out.println("Se agregaron " + cantidadEntrada +
                    " unidades. Stock actualizado: " + this.cantidadStock);
        } else {
            System.out.println("La cantidad debe ser mayor que cero.");
        }
    }

    public double calcularValorTotalStock() {
        return this.cantidadStock * this.precioUnitario;
    }

    public String getReferenciaAlmacen() {
        return referenciaAlmacen;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Datos fijos del producto (según el enunciado)
        String ref = "224";
        int stockInicial = 144;
        double precio = 50.0;

        almacen producto = new almacen(ref, stockInicial, precio);

        System.out.println("Producto: Lápices");
        System.out.println("Referencia: " + producto.getReferenciaAlmacen());
        System.out.println("Cantidad en stock: " + producto.getCantidadStock());
        System.out.println("Precio unitario: $" + producto.getPrecioUnitario());
        System.out.println("Valor total del inventario: $" +
                String.format("%.2f", producto.calcularValorTotalStock()));

        System.out.println("\n--- Entrada de mercancía ---");
        System.out.print("Ingrese la cantidad recibida: ");

        int entrada = scanner.hasNextInt() ? scanner.nextInt() : 0;
        producto.incrementarStock(entrada);

        System.out.println("\n--- Resumen Final ---");
        System.out.println("Stock disponible: " + producto.getCantidadStock());
        System.out.println("Valor total del inventario: $" +
                String.format("%.2f", producto.calcularValorTotalStock()));

        scanner.close();
    }
}
