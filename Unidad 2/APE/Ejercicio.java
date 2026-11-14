/*<>\*/
import java.util.Scanner;

public class Ejercicio{
    public static void main(String[] args) {
        float temperatura, humedad, velc_viento, lluvia_rec, div_adi = 0.0f;
        float TEMP_ALTA = 35.0F;
        float HUMEDAD_BAJA = 20.0F;
        float VIENTO_ALTO = 25.0f;
        float LLUVIA_MIN = 5.0f;
        char vegetacion, alerta;
  
        Scanner sc = new Scanner(System.in);
        //Menú


        //DATOS
        System.out.println("Ingrese la temperatura en °C: ");
        temperatura = sc.nextFloat();
        System.out.println("Ingrese el porcentaje de humedad: ");
        humedad = sc.nextFloat();
        System.out.println("Ingrese la velocidad del viento en km/h: " );
        velc_viento = sc.nextFloat();
        System.out.println("Ingrese el nivel de del agua producido por la lluvia en mm: " );
        lluvia_rec = sc.nextFloat();

        System.out.println("Ingrese el tipo de vegetacion: ");
        System.out.println("Bosque (B)");
        System.out.println("Pradera (p)");
        System.out.println("Matorral (M)");
        vegetacion = sc.next().charAt(0);
        
    }
}   