
import java.util.Scanner;

public class Ej302_control_ventas_comerciales {
    public static void main(String[] args) {

        int n_vendedores = 0;
        int i = 0;
        int registro = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int contador_vendedores = 0;

        float promedio = 0.0f;

        String clasificacion_final = "";
        String entrada = "";

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese cuantos vendedores existen: ");
            entrada = sc.nextLine();
        } while (entrada.equals(""));

        n_vendedores = Integer.parseInt(entrada);

        for (contador_vendedores = 1; contador_vendedores <= n_vendedores; contador_vendedores++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 100 y 5000 dolares");

            for (i = 1; i <= 5; i++) {

                cantidad_registros_validados++;

                do {
                    System.out.print("Ingrese el total vendido del registro " + cantidad_registros_validados + ": ");
                    entrada = sc.nextLine();

                } while (entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 100 || registro > 5000) {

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

            if (promedio >= 4000 && promedio <= 5000) {
                clasificacion_final = "Excelente";
            }

            if (promedio >= 3000 && promedio < 4000) {
                clasificacion_final = "Muy bueno";
            }

            if (promedio >= 2000 && promedio < 3000) {
                clasificacion_final = "Bueno";
            }

            if (promedio >= 1000 && promedio < 2000) {
                clasificacion_final = "Regular";
            }

            if (promedio >= 100 && promedio < 1000) {
                clasificacion_final = "Deficiente";
            }

            System.out.println("-------- Vendedor " + contador_vendedores + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE VENTAS: " + promedio);
            System.out.println("MAYOR VALOR DE VENTA: " + mayor_val);
            System.out.println("MENOR VALOR DE VENTA: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
        }

        sc.close();
    }
}
