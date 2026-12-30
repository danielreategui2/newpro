
import java.util.Scanner;

public class Ej304_sistema_bancario {
    public static void main(String[] args) {

        int n_clientes = 0;
        int i = 0;
        int registro = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int contador_clientes = 0;

        float promedio = 0.0f;

        String clasificacion_final = "";
        String entrada = "";

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese cuantos clientes existen: ");
            entrada = sc.nextLine();

        } while (entrada.equals(""));

        n_clientes = Integer.parseInt(entrada);

        for (contador_clientes = 1; contador_clientes <= n_clientes; contador_clientes++) {

            total_procesado = 0;
            mayor_val = 0;
            menor_val = 0;
            cantidad_registros_validados = 0;
            cantidad_registros_rechazados = 0;

            System.out.println("El registro tiene que contener un valor entre 0 y 10000 dolares");

            for (i = 1; i <= 5; i++) {

                cantidad_registros_validados++;

                do {
                    System.out.print("Ingrese el saldo del registro " + cantidad_registros_validados + ": ");
                    entrada = sc.nextLine();

                } while (entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 0 || registro > 10000) {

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

            if (promedio >= 8000 && promedio <= 10000) {
                clasificacion_final = "Saldo muy alto";
            }

            if (promedio >= 6000 && promedio < 8000) {
                clasificacion_final = "Saldo alto";
            }

            if (promedio >= 4000 && promedio < 6000) {
                clasificacion_final = "Saldo medio";
            }

            if (promedio >= 2000 && promedio < 4000) {
                clasificacion_final = "Saldo bajo";
            }

            if (promedio >= 0 && promedio < 2000) {
                clasificacion_final = "Saldo muy bajo";
            }

            System.out.println("-------- Cliente " + contador_clientes + " --------");
            System.out.println("-------- Separados en grupos de 5 registros --------");
            System.out.println("TOTAL PROCESADO: " + total_procesado);
            System.out.println("CANTIDAD DE REGISTROS VALIDOS: " + cantidad_registros_validados);
            System.out.println("CANTIDAD DE REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE SALDOS: " + promedio);
            System.out.println("MAYOR VALOR DE SALDO: " + mayor_val);
            System.out.println("MENOR VALOR DE SALDO: " + menor_val);
            System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
        }

        sc.close();
    }
}
