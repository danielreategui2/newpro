/*< >\*/
import java.util.Scanner;

public class Ej300_sistema_distribucion_logistica {
    public static void main(String[] args) {
        int n_repartidores = 0;
        int registro = 0;
        int contador_repartidores = 0;
        float promedio = 0.0f;
        String clasificacion = "";  
        String entrada = "";
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Ingrese la cantidad de repartidores: ");
            entrada = sc.next();
        } while(entrada.equals(""));

        n_repartidores = Integer.parseInt(entrada);

        for (contador_repartidores = 1; contador_repartidores <= n_repartidores; contador_repartidores++) {
            int total_procesados = 0;
            int cantidad_registros_validos = 0;
            int cantidad_registros_rechazados = 0;
            int mayor_val = 0;
            int menor_val = 0;
            System.out.print("Ingrese el registro (valor entre 0 y 500): " );

            for (int i = 1; i <= 50; i++) {
                cantidad_registros_validos++;

                do{
                    System.out.println("Ingrese el valor del registro "+cantidad_registros_validos);
                    entrada = sc.next();
                }while(entrada.equals(""));

                registro = Integer.parseInt(entrada);

                while (registro < 0 || registro > 500) {
                    System.out.println("ERROR// Valor fuera del rango.");

                    do{
                        System.out.println("Ingrese nuevamente el registro "+ cantidad_registros_validos);
                        entrada = sc.next();
                    }while(entrada.equals(""));
                    
                    registro = Integer.parseInt(entrada);
                    cantidad_registros_rechazados++;
                }
                if (cantidad_registros_validos == 1) {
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
                total_procesados += registro;
            }
            promedio = (float) total_procesados / 50;
            if(promedio >= 400 && promedio <= 500)
                clasificacion = "Excelente";
            if(promedio >= 300 && promedio < 400)
                clasificacion = "Bueno";
            if(promedio >= 200 && promedio < 300)
                clasificacion = "Regular";
            if(promedio >= 100 && promedio < 200)
                clasificacion = "Malo";
            if(promedio >= 0 && promedio < 100)
                clasificacion = "Pesimo";

            System.out.println("-------- Grupo " + contador_repartidores + " --------");
            System.out.println("-------- Separados en lotes de 50 registros --------");
            System.out.println("TOTAL PROCESADOS: " + total_procesados);
            System.out.println("CANTIDAD REGISTROS VALIDOS: " + cantidad_registros_validos);
            System.out.println("CANTIDAD REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
            System.out.println("PROMEDIO DE REGISTROS INGRESADOS: " + promedio);
            System.out.println("MAYOR VALOR: " + mayor_val);
            System.out.println("MENOR VALOR: " + menor_val);  
            System.out.println("CLASIFICACION FINAL: " + clasificacion);

        }

        sc.close();
    }
}
