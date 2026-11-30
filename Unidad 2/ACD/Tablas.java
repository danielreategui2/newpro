/*<>\*/
import java.util.Scanner;

public class Tablas{
    public static void main(String[] args) {
        int n = 0;
        int tabla = 0;
        int digito = 0;
        
        Scanner sc = new Scanner(System.in);
        //Menú
        System.out.println("Ingrese que tabla quiere presentar: ");
        tabla = sc.nextInt();
        System.out.println("Cuantos multiplos desea presentar: ");
        n = sc.nextInt();
        
        for (int i = 1; i <=n; i++ ){
            digito = tabla * i;
            System.out.println("El resultado es: "+ digito);
        }
    sc.close();
    }
}   