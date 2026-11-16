/*<>\*/
import java.util.Scanner;

public class Hola{
    public static void main(String[] args) {
        float a = 0.0f;
        float b = 0.0f;
        float c = 0.0f;
        int option = 0;
        char contador = 'y';
        //leer
        //scanf
        Scanner sc = new Scanner(System.in);
        //Menú
        while (contador == 'y'){
            System.out.println("Bienvenido a la calculadora \n Menu");
            System.out.println("Opcion 1: Suma");
            System.out.println("Opcion 2: Resta");
            System.out.println("Opcion 3: Multiplicación");
            System.out.println("Opcion 4: División");
            option = sc.nextInt();
            //DATOS
        
            
            System.out.println("Ingrese a: ");
            a = sc.nextFloat();
            System.out.println("Ingrese b: ");
            b = sc.nextFloat();
            switch (option) {
                case 1: 
                    c = a + b;
                    System.out.println(a + " + " + b + " = " + c);
                    break;
                case 2: 
                    c = a - b;
                    System.out.println(a + " - " + b + " = " + c);
                    break;
                case 3: 
                    c = a * b;
                    System.out.println(a + " * " + b + " = " + c);
                    break;
                case 4: 
                    c = a / b;
                    System.out.println(a + " / " + b + " = " + c);
                    break;
                default:
                    System.out.println("Error, por favor ingrese nuevamente un valor del 1 al 4.");
                    break;
            }
            System.out.println("Desea continuar utilizando la calculadora? y/n:");
            contador = sc.next().charAt(0);
        }
        sc.close();
    }
}   