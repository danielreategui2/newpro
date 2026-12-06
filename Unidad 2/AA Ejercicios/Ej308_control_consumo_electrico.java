
import java.util.Scanner;

public class Ej308_control_consumo_electrico {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n_medidores, i, registro, total_procesado;
        int cantidad_registros_validados, cantidad_registros_rechazados;
        int mayor_val, menor_val, contador_medidores;

        double promedio;

        String clasificacion_final, entrada;

        n_medidores = 0;
        registro = 0;
        promedio = 0.0;
        entrada = "";
        clasificacion_final = "";

        do {
            System.out.println("Ingrese cuantos medidores existen: ");
            entrada = sc.nextLine();

        } while (entrada.isEmpty());

        n_medidores = Integer.parseInt(entrada);

        for (contador_medidores = 1; contador_medidores <= n_medidores; contador_medidores++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 1 y 1000");

            for (i = 1; i <= 5; i++) {

                cantidad_registros_validados++;

                do {
                    System.out.println("Ingrese el valor del registro " + cantidad_registros_validados + " en kWh: ");

                    entrada = sc.nextLine();

                } while (entrada.isEmpty());

                registro = Integer.parseInt(entrada);

                while (registro < 1 || registro > 1000) {

                    System.out.println("ERROR: valor fuera del rango.");

                    do {
                        System.out.println("Ingrese nuevamente el registro " + cantidad_registros_validados);

                        entrada = sc.nextLine();

                    } while (entrada.isEmpty());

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

                total_procesado = total_procesado + registro;
            }

            promedio = (double) total_procesado / 5;

            if (promedio >= 800 && promedio <= 1000) {
                clasificacion_final = "Consumo muy alto";
            }

            if (promedio >= 600 && promedio < 800) {
                clasificacion_final = "Consumo alto";
            }

            if (promedio >= 400 && promedio < 600) {
                clasificacion_final = "Consumo moderado";
            }

            if (promedio >= 200 && promedio < 400) {
                clasificacion_final = "Consumo bajo";
            }

            if (promedio >= 1 && promedio < 200) {
                clasificacion_final = "Consumo muy bajo";
            }

            System.out.println("-------- Medidor " + contador_medidores + " --------");
            System.out.println("-------- Separados en lotes de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado + " kWh");
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE CONSUMO: " + promedio + " kWh");
            System.out.println("MAYOR VALOR DE REGISTRO INGRESADO: " + mayor_val + " kWh");
            System.out.println("MENOR VALOR DE REGISTRO INGRESADO: " + menor_val + " kWh");
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);

        }

        sc.close();
    }
}
