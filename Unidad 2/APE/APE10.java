
import java.util.Scanner;

public class APE10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float precio = 0;
        float ttl_cliente = 0;
        float ttl_pagar = 0;

        String cliente = "";

        int n_cliente = 0;
        int cantidad = 0;
        int i = 0;
        int opcion_ = 0;

        System.out.print("Cuantos clientes se van a atender: ");
        n_cliente = sc.nextInt();

        for (i = 1; i <= n_cliente; i++) {

            System.out.print("Ingrese el nombre del cliente: ");
            cliente = sc.next();

            do {
                System.out.println("Ingrese lo que desea ordenar");
                System.out.println("1) Cafe: $1.50");
                System.out.println("2) Sandwich: $2.50");
                System.out.println("3) Jugo natural: $2.00");
                opcion_ = sc.nextInt();

                switch (opcion_) {
                    case 1:
                        precio = 1.50f;
                        break;

                    case 2:
                        precio = 2.50f;
                        break;

                    case 3:
                        precio = 2.00f;
                        break;

                    default:
                        System.out.println("ERROR // Opcion invalida");
                }

            } while (opcion_ < 1 || opcion_ > 3);

            System.out.print("Que cantidad desea comprar: ");
            cantidad = sc.nextInt();

            ttl_cliente = cantidad * precio;
            ttl_pagar = ttl_pagar + ttl_cliente;

            System.out.println("Cliente: " + cliente);
            System.out.println("Total a pagar: $" + ttl_cliente);
        }

        System.out.println("TOTAL RECAUDADO: $" + ttl_pagar);

        sc.close();
    }
}
