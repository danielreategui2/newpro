
import java.util.Scanner;

public class Ej750_sistema_distribucion_logistica {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n_nuevos, i, j, registro;
        int total_rep = 0, total_procesado;
        int cantidad_registros_validados, cantidad_registros_rechazados;
        int mayor_val, menor_val, total_especiales;
        int auxiliar = 1;

        int mayor_total, menor_total, rep_mayor, rep_menor;
        int max_general, min_general, rep_max_reg, rep_min_reg;
        int rep_prom_mayor, rep_prom_menor;

        int total_general = 0, rechazados_general = 0, especiales_general = 0;
        int cont_excelente = 0, cont_bueno = 0, cont_regular = 0;
        int cont_malo = 0, cont_deficiente = 0;

        double mayor_promedio, menor_promedio;
        double promedio, promedio_general;
        double porc_especiales, porc_rechazados;

        String clasificacion_final;

        int[] total_arr = new int[1000];
        int[] mayor_arr = new int[1000];
        int[] menor_arr = new int[1000];
        int[] validados_arr = new int[1000];
        int[] rechazados_arr = new int[1000];
        int[] especiales_arr = new int[1000];
        double[] promedio_arr = new double[1000];
        String[] clasificacion_arr = new String[1000];

        do {

            switch (auxiliar) {

                case 1:

                    if (total_rep == 0) {
                        System.out.println("Ingrese cuantos repartidores existen: ");
                    } else {
                        System.out.println("Ingrese cuantos repartidores adicionales desea ingresar: ");
                    }

                    n_nuevos = sc.nextInt();

                    while (n_nuevos <= 0 || total_rep + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 repartidores.");
                        n_nuevos = sc.nextInt();
                    }

                    for (j = 1; j <= n_nuevos; j++) {

                        total_rep++;

                        total_procesado = 0;
                        mayor_val = 0;
                        menor_val = 0;
                        cantidad_registros_validados = 0;
                        cantidad_registros_rechazados = 0;
                        total_especiales = 0;

                        System.out.println();
                        System.out.println("========== REPARTIDOR " + total_rep + " ==========");
                        System.out.println("Ingrese los 50 registros de paquetes.");
                        System.out.println("El rango permitido es de 0 a 500 paquetes.");

                        for (i = 1; i <= 50; i++) {

                            System.out.println("Ingrese los paquetes del registro " + i + ": ");
                            registro = sc.nextInt();

                            while (registro < 0 || registro > 500) {

                                System.out.println("ERROR: Valor fuera del rango.");

                                cantidad_registros_rechazados++;

                                System.out.println("Ingrese nuevamente los paquetes del registro " + i + ": ");
                                registro = sc.nextInt();
                            }

                            cantidad_registros_validados++;

                            // Detectar valores extremos
                            if (i == 1) {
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

                            // Acumular paquetes del repartidor
                            total_procesado = total_procesado + registro;

                            // Detectar registros especiales
                            if (registro == 500) {
                                total_especiales++;
                            }

                        }

                        promedio = total_procesado / 50.0;

                        // Clasificacion del repartidor
                        if (promedio >= 400) {
                            clasificacion_final = "Excelente";
                            cont_excelente++;
                        } else if (promedio >= 300) {
                            clasificacion_final = "Bueno";
                            cont_bueno++;
                        } else if (promedio >= 200) {
                            clasificacion_final = "Regular";
                            cont_regular++;
                        } else if (promedio >= 100) {
                            clasificacion_final = "Malo";
                            cont_malo++;
                        } else {
                            clasificacion_final = "Deficiente";
                            cont_deficiente++;
                        }

                        // Guardar resultados en los arreglos
                        total_arr[total_rep] = total_procesado;
                        mayor_arr[total_rep] = mayor_val;
                        menor_arr[total_rep] = menor_val;
                        validados_arr[total_rep] = cantidad_registros_validados;
                        rechazados_arr[total_rep] = cantidad_registros_rechazados;
                        especiales_arr[total_rep] = total_especiales;
                        promedio_arr[total_rep] = promedio;
                        clasificacion_arr[total_rep] = clasificacion_final;

                        // Acumuladores generales
                        total_general = total_general + total_procesado;
                        rechazados_general = rechazados_general + cantidad_registros_rechazados;
                        especiales_general = especiales_general + total_especiales;

                        // Resumen parcial
                        System.out.println();
                        System.out.println("-------- RESUMEN DEL REPARTIDOR " + total_rep + " --------");
                        System.out.println("TOTAL DE PAQUETES PROCESADOS: " + total_procesado);
                        System.out.println("REGISTROS VALIDOS: " + cantidad_registros_validados);
                        System.out.println("REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
                        System.out.println("REGISTROS ESPECIALES: " + total_especiales);
                        System.out.println("PROMEDIO: " + promedio);
                        System.out.println("MAYOR VALOR: " + mayor_val);
                        System.out.println("MENOR VALOR: " + menor_val);
                        System.out.println("CLASIFICACION FINAL: " + clasificacion_final);

                    }

                    break;

                case 2:

                    if (total_rep == 0) {

                        System.out.println("No existen repartidores registrados.");

                    } else {

                        System.out.println();
                        System.out.println("========== RESUMEN GENERAL DE REPARTIDORES ==========");

                        for (i = 1; i <= total_rep; i++) {

                            System.out.println();
                            System.out.println("-------- REPARTIDOR " + i + " --------");
                            System.out.println("TOTAL DE PAQUETES: " + total_arr[i]);
                            System.out.println("REGISTROS VALIDOS: " + validados_arr[i]);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados_arr[i]);
                            System.out.println("REGISTROS ESPECIALES: " + especiales_arr[i]);
                            System.out.println("PROMEDIO: " + promedio_arr[i]);
                            System.out.println("MAYOR VALOR: " + mayor_arr[i]);
                            System.out.println("MENOR VALOR: " + menor_arr[i]);
                            System.out.println("CLASIFICACION: " + clasificacion_arr[i]);

                        }

                        // Inicializar comparaciones
                        mayor_total = total_arr[1];
                        menor_total = total_arr[1];
                        rep_mayor = 1;
                        rep_menor = 1;

                        max_general = mayor_arr[1];
                        min_general = menor_arr[1];
                        rep_max_reg = 1;
                        rep_min_reg = 1;

                        mayor_promedio = promedio_arr[1];
                        menor_promedio = promedio_arr[1];
                        rep_prom_mayor = 1;
                        rep_prom_menor = 1;

                        // Comparar resultados entre repartidores
                        for (i = 2; i <= total_rep; i++) {

                            if (total_arr[i] > mayor_total) {
                                mayor_total = total_arr[i];
                                rep_mayor = i;
                            }

                            if (total_arr[i] < menor_total) {
                                menor_total = total_arr[i];
                                rep_menor = i;
                            }

                            // Comparar registros individuales
                            if (mayor_arr[i] > max_general) {
                                max_general = mayor_arr[i];
                                rep_max_reg = i;
                            }

                            if (menor_arr[i] < min_general) {
                                min_general = menor_arr[i];
                                rep_min_reg = i;
                            }

                            // Comparar promedios
                            if (promedio_arr[i] > mayor_promedio) {
                                mayor_promedio = promedio_arr[i];
                                rep_prom_mayor = i;
                            }

                            if (promedio_arr[i] < menor_promedio) {
                                menor_promedio = promedio_arr[i];
                                rep_prom_menor = i;
                            }

                        }

                        // Calcular estadisticas generales
                        promedio_general = total_general / (total_rep * 50.0);

                        porc_especiales = (especiales_general / (total_rep * 50.0)) * 100;

                        porc_rechazados = (rechazados_general /
                                ((total_rep * 50.0) + rechazados_general)) * 100;

                        System.out.println();
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE REPARTIDORES: " + total_rep);
                        System.out.println("TOTAL GENERAL DE PAQUETES: " + total_general);
                        System.out.println("PROMEDIO GENERAL POR REGISTRO: " + promedio_general);

                        System.out.println();
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR REGISTRO: " + max_general);
                        System.out.println("PERTENECE AL REPARTIDOR: " + rep_max_reg);
                        System.out.println("MENOR REGISTRO: " + min_general);
                        System.out.println("PERTENECE AL REPARTIDOR: " + rep_min_reg);

                        System.out.println();
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("REGISTROS ESPECIALES: " + especiales_general);
                        System.out.println("PORCENTAJE DE ESPECIALES: " + porc_especiales + "%");
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_general);
                        System.out.println("PORCENTAJE DE RECHAZADOS: " + porc_rechazados + "%");

                        System.out.println();
                        System.out.println("========== CLASIFICACIONES ==========");
                        System.out.println("EXCELENTE: " + cont_excelente);
                        System.out.println("BUENO: " + cont_bueno);
                        System.out.println("REGULAR: " + cont_regular);
                        System.out.println("MALO: " + cont_malo);
                        System.out.println("DEFICIENTE: " + cont_deficiente);

                        System.out.println();
                        System.out.println("========== COMPARACION DE TOTALES ==========");
                        System.out.println("MAYOR TOTAL: REPARTIDOR " + rep_mayor);
                        System.out.println("CANTIDAD: " + mayor_total);
                        System.out.println("MENOR TOTAL: REPARTIDOR " + rep_menor);
                        System.out.println("CANTIDAD: " + menor_total);

                        System.out.println();
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: REPARTIDOR " + rep_prom_mayor);
                        System.out.println("PROMEDIO: " + mayor_promedio);
                        System.out.println("MENOR PROMEDIO: REPARTIDOR " + rep_prom_menor);
                        System.out.println("PROMEDIO: " + menor_promedio);

                    }

                    break;

                case 3:

                    System.out.println("Operacion finalizada.");

                    break;

                default:

                    System.out.println("ERROR: Opcion no valida.");

                    break;
            }

            if (auxiliar != 3) {

                System.out.println();
                System.out.println("========== MENU PRINCIPAL ==========");
                System.out.println("1) Ingresar mas repartidores");
                System.out.println("2) Mostrar resumenes de todos los repartidores");
                System.out.println("3) Salir");
                System.out.println("Seleccione una opcion: ");

                auxiliar = sc.nextInt();
            }

        } while (auxiliar != 3);

        System.out.println("Fin de la operacion.");

        sc.close();
    }
}
