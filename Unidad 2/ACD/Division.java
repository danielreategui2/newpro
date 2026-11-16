/*<>\*/

import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int dividendo, divisor, contador = 0;
        System.out.println("Ingrese dividendo: ");
        dividendo = sn.nextInt();
        System.out.println("Ingrese divisor: ");
        divisor = sn.nextInt();

        while(dividendo >= divisor & divisor >0){
            dividendo = dividendo-divisor;
            contador++;
        }
        if (contador >0){
            System.out.println("El resultado es: "+ contador);
            System.out.println("El residuo es: "+dividendo);
        }else
            System.out.println("Error: No se puede diviidir para 0.");
        
        sn.close();
    }
}
