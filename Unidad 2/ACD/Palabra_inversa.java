/*<>\*/
import java.util.Scanner;


public class Palabra_inversa {
    public static void main(String[] args) {
        String palabra = "";
        String res = "";
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una palabra: ");
        palabra = sc.next();
        for (int i = palabra.length()-1; i >=0; i--){
            res = res+palabra.charAt(i);
        }
        System.out.println("La palabra invertida es: "+res);
    }
}
