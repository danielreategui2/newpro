
import java.util.Scanner;

public class Ej307_gestion_biblioteca {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n_lectores, i, registro, total_procesado;
        int cantidad_registros_validados, cantidad_registros_rechazados;
        int mayor_val, menor_val, contador_lectores;

        double promedio;

        String clasificacion_final, entrada;

        n_lectores = 0;
        registro = 0;
        promedio = 0.0;
        entrada = "";
        clasificacion_final = "";

        do {
            System.out.println("Ingrese cuantos lectores existen: ");
            entrada = sc.nextLine();

        } while (entrada.isEmpty());

        n_lectores = Integer.parseInt(entrada);

        for (contador_lectores = 1; contador_lectores <= n_lectores; contador_lectores++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 0 y 30 libros");

            for (i = 1; i <= 5; i++) {

                cantidad_registros_validados++;

                do {
                    System.out.println("Ingrese la cantidad de libros prestados del registro " + cantidad_registros_validados);
                    entrada = sc.nextLine();

                } while (entrada.isEmpty());

                registro = Integer.parseInt(entrada);

                while (registro < 0 || registro > 30) {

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

            if (promedio >= 25 && promedio <= 30) {
                clasificacion_final = "Prestamo muy alto";
            }

            if (promedio >= 20 && promedio < 25) {
                clasificacion_final = "Prestamo alto";
            }

            if (promedio >= 15 && promedio < 20) {
                clasificacion_final = "Prestamo moderado";
            }

            if (promedio >= 10 && promedio < 15) {
                clasificacion_final = "Prestamo bajo";
            }

            if (promedio >= 0 && promedio < 10) {
                clasificacion_final = "Prestamo muy bajo";
            }

            System.out.println("-------- Lector " + contador_lectores + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE LIBROS PRESTADOS: " + promedio);
            System.out.println("MAYOR CANTIDAD DE LIBROS PRESTADOS: " + mayor_val);
            System.out.println("MENOR CANTIDAD DE LIBROS PRESTADOS: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);

        }

        sc.close();
    }
}
