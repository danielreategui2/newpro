package examen;
import java.util.Scanner;

public class Examen_u2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c1 = 0;
        long res = 0;
        String col = "";
        System.out.print("Ingrese los colores de las resistencias: ");
        System.out.println("1. Negro,   2. Marrón,   3. Rojo,   4. Naranja,   5. Amarillo,   6. Verde,   7. Azul,   8. Violeta,   9. Gris,   10. Blanco");
        for (int i = 1; i <= 2; i++) {
            c1 = sc.nextInt();
            col = col+(c1-1);
        }
        res = Long.parseLong(col);
        c1 = sc.nextInt();
        switch (c1) {
            case 1:
                c1 = 1;         
                break;
            case 2:
                c1 = 10;                
                break;
                
            case 3:
                c1 = 100;                
                break;
                
            case 4:
                c1 = 1000;                
                break;
                
            case 5:
                c1 = 10000;                
                break;
                
            case 6:
                c1 = 100000;                
                break;
                
            case 7:
                c1 = 1000000;          
                break;
                
            case 8:
                c1 = 10000000;       
                break;
                
            case 9:
                c1 = 100000000;           
                break;
                
            case 10:
                c1 = 1000000000;       
                break;
                
            default:
                System.out.println("ERROR// opcion no valida.");
                break;
        }
        res = res * c1;
        System.out.println("La resistencia es de: "+res+"ohms");
    }
    
}