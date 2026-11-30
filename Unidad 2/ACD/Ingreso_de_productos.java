/*<>\*/
import java.util.Scanner;
public class Ingreso_de_productos {
    public static void main(String[] args) {
        int compras = 0;
        float precio = 0.0f;
        float precio_ttl = 0.0f;
        char okey = 'y';
        Scanner sc = new Scanner(System.in);
        while (okey == 'y'){
            System.out.println("Ingrese el precio de la compra:");
            precio = sc.nextFloat();
            precio_ttl = precio_ttl + precio;
            compras++;
            System.out.println("Desea ingresar otro producto? y/n: ");
            okey = sc.next().charAt(0);
        }
        if (precio_ttl>100){
            System.out.println("El precio original es de: "+precio_ttl);
            precio_ttl = precio_ttl-(precio_ttl*(float)0.05);
            System.out.println("El descuento fue del 5%");
        }
        System.out.println("El total a pagar es: "+precio_ttl);
        System.out.println("La cantidad de productos comprados es de: "+compras);
        sc.close();
    }

}
