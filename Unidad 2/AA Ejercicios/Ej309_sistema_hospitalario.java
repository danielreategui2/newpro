
import java.util.Scanner;

public class Ej309_sistema_hospitalario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n_pacientes, i, registro, total_procesado;
        int cantidad_registros_validados, cantidad_registros_rechazados;
        int mayor_val, menor_val, contador_pacientes;

        double promedio;

        String clasificacion_final, entrada;

        n_pacientes = 0;
        registro = 0;
        promedio = 0.0;
        entrada = "";
        clasificacion_final = "";

        do {
            System.out.println("Ingrese cuantos pacientes existen: ");
            entrada = sc.nextLine();

        } while (entrada.isEmpty());

        n_pacientes = Integer.parseInt(entrada);

        for (contador_pacientes = 1; contador_pacientes <= n_pacientes; contador_pacientes++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 1 y 100");

            for (i = 1; i <= 5; i++) {

                do {
                    System.out.println("Ingrese el nivel de prioridad del registro " + i + ": ");
                    entrada = sc.nextLine();

                } while (entrada.isEmpty());

                registro = Integer.parseInt(entrada);

                while (registro < 1 || registro > 100) {

                    System.out.println("ERROR: valor fuera del rango.");

                    do {
                        System.out.println("Ingrese nuevamente el registro " + i + ": ");
                        entrada = sc.nextLine();

                    } while (entrada.isEmpty());

                    registro = Integer.parseInt(entrada);

                    cantidad_registros_rechazados++;
                }

                cantidad_registros_validados++;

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

            if (promedio >= 80 && promedio <= 100) {
                clasificacion_final = "Prioridad critica";
            }

            if (promedio >= 60 && promedio < 80) {
                clasificacion_final = "Prioridad alta";
            }

            if (promedio >= 40 && promedio < 60) {
                clasificacion_final = "Prioridad moderada";
            }

            if (promedio >= 20 && promedio < 40) {
                clasificacion_final = "Prioridad baja";
            }

            if (promedio >= 1 && promedio < 20) {
                clasificacion_final = "Prioridad muy baja";
            }

            System.out.println("\n-------- Paciente " + contador_pacientes + " --------");
            System.out.println("-------- Separados en lotes de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE PRIORIDAD: " + promedio);
            System.out.println("MAYOR VALOR DE REGISTRO INGRESADO: " + mayor_val);
            System.out.println("MENOR VALOR DE REGISTRO INGRESADO: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);

        }

        sc.close();
    }
}
