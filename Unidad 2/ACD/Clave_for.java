/*< >\*/
import java.util.Scanner;
public class Clave_for {
    public static void main(String[] args) {
        String clave = " ";
        String clave_v = "DAni.20099";
        int aux = 0;
        Scanner sc = new Scanner(System.in);
        for (int i =0; i<3; i++){
            aux = aux+1;
            System.out.println("Ingrese la contrasena: ");
            clave = sc.next();
            if (clave_v.equals(clave)){
                System.out.println("El sistema ingreso correctamente");
                break;
            }            
        }
        if (aux==3){
            System.out.println("Acceso denegado");
        }
        sc.close();
    }

}
