
import java.util.Scanner;

public class Ejercicio_unidad1 {
    public static void main(String[] args) {
        float nivel_rio, lluvia_acumulada, velocidad_viento;
        float temperatura, div_adi;

        float NIVEL_ALERTA_AMARILLA = 5.0f;
        float NIVEL_ALERTA_ROJA = 7.0f;
        float LLUVIA_MAX = 50.0f;

        String tipo_suelo = "", alerta = "";

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nivel del rio en metros (m): ");
        nivel_rio = sc.nextFloat();

        System.out.println("Ingrese el nivel de lluvia acumulada en milimetros (mm): ");
        lluvia_acumulada = sc.nextFloat();

        System.out.println("Ingrese la velocidad del viento (km/h): ");
        velocidad_viento = sc.nextFloat();

        System.out.println("Ingrese la temperatura en grados Celsius: ");
        temperatura = sc.nextFloat();

        System.out.println("Ingrese el tipo de suelo:");
        System.out.println("Permeable (P)");
        System.out.println("Impermeable (I)");

        tipo_suelo = sc.next();

        if (tipo_suelo.equalsIgnoreCase("P") || tipo_suelo.equalsIgnoreCase("I")) {

            if ((nivel_rio >= NIVEL_ALERTA_ROJA) ||((nivel_rio >= NIVEL_ALERTA_AMARILLA) && (lluvia_acumulada >= LLUVIA_MAX))) {
                alerta = "ALERTA ROJA!";
                System.out.println(alerta);
            } else {
                if (NIVEL_ALERTA_AMARILLA > nivel_rio && LLUVIA_MAX > lluvia_acumulada) {
                    alerta = "ALERTA AMARILLA!";
                    System.out.println(alerta);
                } else {
                    alerta = "Niveles normales";
                    System.out.println(alerta);
                }
            }
            div_adi = ((int) lluvia_acumulada) % 10;

            System.out.println("\n--------- RESUMEN ----------");
            System.out.println("El nivel del rio se encuentra en: " + nivel_rio + " m");
            System.out.println("La lluvia acumulada es de: " + lluvia_acumulada + " mm");
            System.out.println("Existe un viento de: " + velocidad_viento + " km/h");
            System.out.println("El clima presenta una temperatura de: " + temperatura + " °C");
            System.out.println("El tipo de suelo es: " + tipo_suelo);
            System.out.println("Calculo adicional (Residuos de lluvia): " + div_adi);

        } else {

            System.out.println("Error: Tipo de suelo incorrecto");
        }

        sc.close();
    }
}
