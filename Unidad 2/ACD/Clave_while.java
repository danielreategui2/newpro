/*<>\*/
import java.util.Scanner;
public class Clave_while {
    public static void main(String[] args) {
        String clave = " ";
        String clave_v = "DAni.20099";
        int intentos = 1;
        Scanner sc = new Scanner(System.in);
        while (!clave.equals(clave_v) && intentos <=3){
            intentos = intentos+1;
            System.out.println("Ingrese la contrasena: ");
            clave = sc.next();
            if (clave.equals(clave_v)){
                System.out.println("El sistema ingreso correctamente");
                break;
            }else{
                if (!clave.equals(clave_v) && intentos <=3){
                    System.out.println("Contraseña incorrecta");
                }else{
                    System.out.println("LLego al limite de intentos");
                    break;
                }

            }
        }
        
        
        sc.close();
    }

}
