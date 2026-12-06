
import java.util.Scanner;

public class Ej301_sistema_calificaciones_academicas {
    public static void main(String[] args) {
        int n_estudiantes = 0;
        int registro = 0;
        int contador_estudiantes = 0;
        float promedio = 0.0f;
        String clasificacion_final = "";
        String entrada = "";

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese cuantos estudiantes existen: ");
            entrada = sc.next();
        } while (entrada.equals(""));

        n_estudiantes = Integer.parseInt(entrada);

        for (contador_estudiantes = 1; contador_estudiantes <= n_estudiantes; contador_estudiantes++) {
            int total_procesado = 0;
            int cantidad_registros_validados = 0;
            int cantidad_registros_rechazados = 0;
            int mayor_val = 0;
            int menor_val = 0;

            System.out.println("El registro tiene que contener un valor entre 0 y 100");

            for (int i = 1; i <= 5; i++) {
                cantidad_registros_validados++;

                do {
                    System.out.println("Ingrese el valor del registro " + cantidad_registros_validados);
                    entrada = sc.next();
                } while (entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 0 || registro > 100) {
                    System.out.println("ERROR: valor fuera del rango.");

                    do {
                        System.out.println("Ingrese nuevamente el registro " + cantidad_registros_validados);
                        entrada = sc.next();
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
                    }
                    if (registro < menor_val) {
                        menor_val = registro;
                    }
                }

                total_procesado += registro;
            }

            promedio = (float) total_procesado / 5;

            if (promedio >= 90 && promedio <= 100) {
                clasificacion_final = "Excelente";
            }
            if (promedio >= 85 && promedio < 90) {
                clasificacion_final = "Muy bueno";
            }
            if (promedio >= 80 && promedio < 85) {
                clasificacion_final = "Bueno";
            }
            if (promedio >= 70 && promedio < 80) {
                clasificacion_final = "Regular";
            }
            if (promedio >= 0 && promedio < 70) {
                clasificacion_final = "Deficiente";
            }

            System.out.println("-------- Estudiante " + contador_estudiantes + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("SUMA DE CALIFICACIONES: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE REGISTROS INGRESADOS: " + promedio);
            System.out.println("MAYOR VALOR DE REGISTRO INGRESADO: " + mayor_val);
            System.out.println("MENOR VALOR DE REGISTRO INGRESADO: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
        }

        sc.close();
    }
}
