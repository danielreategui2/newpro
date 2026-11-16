import java.util.Scanner;

public class promedio_edad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        int edad = 0;    
        float promedio = 0.0f;
        char option = 'y';
        while (option =='y'){
            System.out.println("Ingrese la edad: ");
            edad = edad + sc.nextInt();
            contador++;
            System.out.println("Requiere ingresar otra edad? y/n: ");
            option = sc.next().charAt(0);

        }

        promedio = (float)edad/ (float)contador;
        System.out.println("El promedio de edad es: " + promedio);

        sc.close();

    }
}
