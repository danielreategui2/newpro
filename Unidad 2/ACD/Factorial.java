/*<>\*/
import java.util.Scanner;

public class Factorial{
    public static void main(String[] args) {
        int factorial = 0;
        //leer
        //scanf
        Scanner sc = new Scanner(System.in);
        //Menú
        System.out.println("Ingrese el factorial que desea presentar: ");
        factorial = sc.nextInt();
        for (int i = factorial-1; i>0 ; i--){
            factorial = factorial*i;
            System.out.println("El factorial "+ i+" es: "+factorial);
        }




        sc.close();
    }
}   