
import java.util.Scanner;

public class Ej303_administracion_inventario {
    public static void main(String[] args) {

        int n_productos = 0;
        int i = 0;
        int registro = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int contador_productos = 0;

        float promedio = 0.0f;

        String clasificacion_final = "";
        String entrada = "";

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese cuantos productos existen: ");
            entrada = sc.nextLine();

        } while (entrada.equals(""));

        n_productos = Integer.parseInt(entrada);

        for (contador_productos = 1; contador_productos <= n_productos; contador_productos++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 0 y 1000 unidades");

            for (i = 1; i <= 5; i++) {

                cantidad_registros_validados++;

                do {
                    System.out.print("Ingrese el stock del registro "+ cantidad_registros_validados + ": ");
                    entrada = sc.nextLine();

                } while (entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 0 || registro > 1000) {

                    System.out.println("ERROR: valor fuera del rango.");

                    do {
                        System.out.print("Ingrese nuevamente el registro "+ cantidad_registros_validados + ": ");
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

            if (promedio >= 800 && promedio <= 1000) {
                clasificacion_final = "Stock alto";
            }

            if (promedio >= 600 && promedio < 800) {
                clasificacion_final = "Stock suficiente";
            }

            if (promedio >= 400 && promedio < 600) {
                clasificacion_final = "Stock moderado";
            }

            if (promedio >= 200 && promedio < 400) {
                clasificacion_final = "Stock bajo";
            }

            if (promedio >= 0 && promedio < 200) {
                clasificacion_final = "Stock critico";
            }

            System.out.println("-------- Producto " + contador_productos + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE STOCK: " + promedio);
            System.out.println("MAYOR VALOR DE STOCK: " + mayor_val);
            System.out.println("MENOR VALOR DE STOCK: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
        }

        sc.close();
    }
}
