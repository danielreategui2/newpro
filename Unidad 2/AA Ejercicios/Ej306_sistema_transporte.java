
import java.util.Scanner;

public class Ej306_sistema_transporte {
    public static void main(String[] args) {
        int n_conductores = 0;
        int i = 0;
        int registro = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int contador_conductores = 0;

        float promedio = 0.0f;

        String clasificacion_final = "";
        String entrada = "";

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese cuantos conductores existen: ");
            entrada = sc.nextLine();
        } while (entrada.equals(""));

        n_conductores = Integer.parseInt(entrada);

        for (contador_conductores = 1; contador_conductores <= n_conductores; contador_conductores++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 1 y 500 kilometros");

            for (i = 1; i <= 5; i++) {
                cantidad_registros_validados++;

                do {
                    System.out.print("Ingrese la distancia recorrida del registro " + cantidad_registros_validados + ": ");
                    entrada = sc.nextLine();
                } while (entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 1 || registro > 500) {
                    System.out.println("ERROR: valor fuera del rango.");

                    do {
                        System.out.print("Ingrese nuevamente el registro " + cantidad_registros_validados + ": ");
                        entrada = sc.nextLine();
                    } while (entrada.equals(""));

                    registro = Integer.parseInt(entrada);
                    cantidad_registros_rechazados++;
                }

                if (cantidad_registros_validados == 1) {
                    mayor_val = registro;
                    menor_val = registro;
                } else {
                    if (registro > mayor_val) {
                        mayor_val = registro;
                    } else {
                        if (registro < menor_val) {
                            menor_val = registro;
                        }
                    }
                }

                total_procesado += registro;
            }

            promedio = (float) total_procesado / 5;

            if (promedio >= 400 && promedio <= 500) {
                clasificacion_final = "Distancia muy alta";
            }

            if (promedio >= 300 && promedio < 400) {
                clasificacion_final = "Distancia alta";
            }

            if (promedio >= 200 && promedio < 300) {
                clasificacion_final = "Distancia moderada";
            }

            if (promedio >= 100 && promedio < 200) {
                clasificacion_final = "Distancia baja";
            }

            if (promedio >= 1 && promedio < 100) {
                clasificacion_final = "Distancia muy baja";
            }

            System.out.println("-------- Conductor " + contador_conductores + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE DISTANCIA RECORRIDA: " + promedio);
            System.out.println("MAYOR DISTANCIA RECORRIDA: " + mayor_val);
            System.out.println("MENOR DISTANCIA RECORRIDA: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
        }

        sc.close();
    }
}
