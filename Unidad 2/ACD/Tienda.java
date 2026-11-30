
import java.util.Scanner;

public class Tienda {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String codigo = "";
        String cliente = "";
        String producto = "";
        String historial = "";
        String detalleProductos = "";

        int cantidad = 0;
        int contadorVentas = 0;

        float precio = 0.0f;
        float subtotal = 0.0f;
        float totalVenta = 0.0f;
        float totalDia = 0.0f;

        do {
            System.out.println("\nRegistro de Venta");

            System.out.println("Ingrese el codigo de venta o ingrese Fin si quiere terminar la operacion: ");
            codigo = sc.nextLine();

            if (codigo.equalsIgnoreCase("Fin")) {
                break;
            }

            System.out.print("Nombre del cliente: ");
            cliente = sc.nextLine();

            do {

                System.out.println("\nDATOS DEL PRODUCTO");

                System.out.print("Producto: ");
                producto = sc.nextLine();

                System.out.print("Cantidad unitaria: ");
                cantidad = sc.nextInt();

                System.out.print("Precio unitario: ");
                precio = sc.nextFloat();

                sc.nextLine();

                subtotal = cantidad * precio;

                totalVenta = totalVenta + subtotal;

                detalleProductos +="Producto: " + producto +"\nCantidad: " + cantidad +"\nPrecio unitario: $" + precio +"\nPrecio total: $" + subtotal + "\n";

                System.out.print("¿Desea agregar otro producto? (Si/No): ");

            } while (sc.nextLine().equalsIgnoreCase("Si"));

            contadorVentas++;
            totalDia += totalVenta;

            historial +="\nCodigo de venta: " + codigo +"\nCliente: " + cliente +"\n" + detalleProductos +"TOTAL DE LA VENTA: $" + totalVenta;

            System.out.println("\nTotal de la venta: $" + totalVenta);

        } while (true);

        System.out.println("\nFACTURAS DEL DIA");
        System.out.println("Ventas procesadas: " + contadorVentas);
        System.out.println("Total de ventas: $" + totalDia);

        System.out.println("\n HISTORIAL DE VENTAS ");
        
        if (contadorVentas == 0) {
            System.out.println("No se registraron ventas.");
        } else {
            System.out.println(historial);
        }

        sc.close();
    }
}
