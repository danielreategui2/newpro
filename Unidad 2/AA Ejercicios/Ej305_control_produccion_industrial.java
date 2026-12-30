
import java.util.Scanner;

public class Ej305_control_produccion_industrial {
    public static void main(String[] args) {

        int n_operarios = 0;
        int i = 0;
        int registro = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int contador_operarios = 0;

        float promedio = 0.0f;

        String clasificacion_final = "";
        String entrada = "";

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese cuantos operarios existen: ");
            entrada = sc.nextLine();

        } while (entrada.equals(""));

        n_operarios = Integer.parseInt(entrada);

        for (contador_operarios = 1; contador_operarios <= n_operarios; contador_operarios++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 10 y 2000 unidades");

            for (i = 1; i <= 5; i++) {

                cantidad_registros_validados++;

                do {
                    System.out.print("Ingrese la produccion del registro " + cantidad_registros_validados + ": ");
                    entrada = sc.nextLine();

                } while (entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 10 || registro > 2000) {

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

            if (promedio >= 1600 && promedio <= 2000) {
                clasificacion_final = "Produccion excelente";
            }

            if (promedio >= 1200 && promedio < 1600) {
                clasificacion_final = "Produccion muy buena";
            }

            if (promedio >= 800 && promedio < 1200) {
                clasificacion_final = "Produccion buena";
            }

            if (promedio >= 400 && promedio < 800) {
                clasificacion_final = "Produccion regular";
            }

            if (promedio >= 10 && promedio < 400) {
                clasificacion_final = "Produccion deficiente";
            }

            System.out.println("-------- Operario " + contador_operarios + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE PRODUCCION: " + promedio);
            System.out.println("MAYOR VALOR DE PRODUCCION: " + mayor_val);
            System.out.println("MENOR VALOR DE PRODUCCION: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
        }

        sc.close();
    }
}
