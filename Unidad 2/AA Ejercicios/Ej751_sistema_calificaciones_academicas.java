
import java.util.Scanner;

public class Ej751_sistema_calificaciones_academicas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0;
        int i = 0;
        int j = 0;
        int registro = 0;
        int total_est = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int total_especiales = 0;
        int auxiliar = 1;
        int periodo = 0;
        int rechazados_est = 0;
        int especiales_est = 0;

        int est_mayor = 0;
        int est_menor = 0;
        int est_max_reg = 0;
        int est_min_reg = 0;
        int est_prom_mayor = 0;
        int est_prom_menor = 0;

        int cont_excelente = 0;
        int cont_muy_bueno = 0;
        int cont_bueno = 0;
        int cont_regular = 0;
        int cont_deficiente = 0;

        double mayor_total = 0;
        double menor_total = 0;
        double max_general = 0;
        double min_general = 0;

        double total_general = 0;
        double rechazados_general = 0;
        double especiales_general = 0;

        double promedio = 0;
        double promedio_1 = 0;
        double promedio_2 = 0;
        double promedio_general = 0;
        double promedio_final = 0;
        double mayor_promedio = 0;
        double menor_promedio = 0;
        double porc_especiales = 0;
        double porc_rechazados = 0;

        double mayor_1 = 0;
        double menor_1 = 0;
        double mayor_2 = 0;
        double menor_2 = 0;
        double total_1 = 0;
        double total_2 = 0;

        String clasificacion_final = "";
        String clasificacion_1 = "";
        String clasificacion_2 = "";
        String comparacion = "";

        double[] total_arr = new double[1001];
        double[] rechazados_arr = new double[1001];
        double[] especiales_arr = new double[1001];

        double[] mayor_arr = new double[1001];
        double[] menor_arr = new double[1001];

        double[] promedio_1_arr = new double[1001];
        double[] promedio_2_arr = new double[1001];
        double[] promedio_arr = new double[1001];

        double[] mayor_1_arr = new double[1001];
        double[] menor_1_arr = new double[1001];
        double[] mayor_2_arr = new double[1001];
        double[] menor_2_arr = new double[1001];

        String[] clasificacion_1_arr = new String[1001];
        String[] clasificacion_2_arr = new String[1001];
        String[] clasificacion_arr = new String[1001];

        String[] comparacion_arr = new String[1001];

        do {

            switch (auxiliar) {

                case 1:

                    if (total_est == 0) {
                        System.out.println("Ingrese cuantos estudiantes existen: ");
                    } else {
                        System.out.println("Ingrese cuantos estudiantes adicionales desea ingresar: ");
                    }

                    n_nuevos = sc.nextInt();

                    while (n_nuevos <= 0 || total_est + n_nuevos > 1000) {

                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 estudiantes.");

                        n_nuevos = sc.nextInt();
                    }

                    for (j = 1; j <= n_nuevos; j++) {

                        total_est = total_est + 1;

                        total_1 = 0;
                        total_2 = 0;
                        rechazados_est = 0;
                        especiales_est = 0;

                        System.out.println();
                        System.out.println("========== ESTUDIANTE " + total_est + " ==========");

                        for (periodo = 1; periodo <= 2; periodo++) {

                            total_procesado = 0;
                            mayor_val = 0;
                            menor_val = 0;
                            cantidad_registros_validados = 0;
                            cantidad_registros_rechazados = 0;
                            total_especiales = 0;

                            System.out.println();
                            System.out.println("========== PERIODO " + periodo + " ==========");
                            System.out.println("Ingrese las 5 calificaciones.");
                            System.out.println("El rango permitido es de 0 a 100 puntos.");

                            for (i = 1; i <= 5; i++) {

                                System.out.println("Ingrese la calificacion " + i + ": ");
                                registro = sc.nextInt();

                                while (registro < 0 || registro > 100) {

                                    System.out.println("ERROR: Valor fuera del rango.");

                                    cantidad_registros_rechazados =
                                            cantidad_registros_rechazados + 1;

                                    System.out.println("Ingrese nuevamente la calificacion " + i + ": ");
                                    registro = sc.nextInt();
                                }

                                cantidad_registros_validados =
                                        cantidad_registros_validados + 1;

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

                                total_procesado = total_procesado + registro;

                                if (registro == 100) {
                                    total_especiales = total_especiales + 1;
                                }

                            }

                            promedio = total_procesado / 5.0;

                            if (promedio >= 90) {

                                clasificacion_final = "Excelente";

                            } else if (promedio >= 85) {

                                clasificacion_final = "Muy bueno";

                            } else if (promedio >= 80) {

                                clasificacion_final = "Bueno";

                            } else if (promedio >= 70) {

                                clasificacion_final = "Regular";

                            } else {

                                clasificacion_final = "Deficiente";
                            }

                            if (periodo == 1) {

                                total_1 = total_procesado;
                                promedio_1 = promedio;
                                mayor_1 = mayor_val;
                                menor_1 = menor_val;
                                clasificacion_1 = clasificacion_final;

                            } else {

                                total_2 = total_procesado;
                                promedio_2 = promedio;
                                mayor_2 = mayor_val;
                                menor_2 = menor_val;
                                clasificacion_2 = clasificacion_final;
                            }

                            rechazados_est = rechazados_est + cantidad_registros_rechazados;
                            especiales_est = especiales_est + total_especiales;

                            System.out.println();
                            System.out.println("-------- RESUMEN DEL PERIODO " + periodo + " --------");
                            System.out.println("SUMA DE CALIFICACIONES: " + total_procesado);
                            System.out.println("REGISTROS VALIDOS: " + cantidad_registros_validados);
                            System.out.println("REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
                            System.out.println("REGISTROS ESPECIALES: " + total_especiales);
                            System.out.println("PROMEDIO: " + promedio);
                            System.out.println("MAYOR CALIFICACION: " + mayor_val);
                            System.out.println("MENOR CALIFICACION: " + menor_val);
                            System.out.println("CLASIFICACION: " + clasificacion_final);

                        }

                        promedio_final = (promedio_1 + promedio_2) / 2.0;

                        if (promedio_2 > promedio_1) {

                            comparacion = "Mejoro su rendimiento";

                        } else if (promedio_2 < promedio_1) {

                            comparacion = "Disminuyo su rendimiento";

                        } else {

                            comparacion = "Mantuvo el mismo rendimiento";
                        }

                        if (promedio_final >= 90) {

                            clasificacion_final = "Excelente";
                            cont_excelente++;

                        } else if (promedio_final >= 85) {

                            clasificacion_final = "Muy bueno";
                            cont_muy_bueno++;

                        } else if (promedio_final >= 80) {

                            clasificacion_final = "Bueno";
                            cont_bueno++;

                        } else if (promedio_final >= 70) {

                            clasificacion_final = "Regular";
                            cont_regular++;

                        } else {

                            clasificacion_final = "Deficiente";
                            cont_deficiente++;
                        }

                        total_arr[total_est] = total_1 + total_2;
                        rechazados_arr[total_est] = rechazados_est;
                        especiales_arr[total_est] = especiales_est;

                        mayor_arr[total_est] = mayor_1;
                        menor_arr[total_est] = menor_1;

                        if (mayor_2 > mayor_arr[total_est]) {
                            mayor_arr[total_est] = mayor_2;
                        }

                        if (menor_2 < menor_arr[total_est]) {
                            menor_arr[total_est] = menor_2;
                        }

                        promedio_1_arr[total_est] = promedio_1;
                        promedio_2_arr[total_est] = promedio_2;
                        promedio_arr[total_est] = promedio_final;

                        mayor_1_arr[total_est] = mayor_1;
                        menor_1_arr[total_est] = menor_1;
                        mayor_2_arr[total_est] = mayor_2;
                        menor_2_arr[total_est] = menor_2;

                        clasificacion_1_arr[total_est] = clasificacion_1;
                        clasificacion_2_arr[total_est] = clasificacion_2;
                        clasificacion_arr[total_est] = clasificacion_final;
                        comparacion_arr[total_est] = comparacion;

                        total_general = total_general + total_1 + total_2;
                        rechazados_general = rechazados_general + rechazados_est;
                        especiales_general = especiales_general + especiales_est;

                        System.out.println();
                        System.out.println("========== RESUMEN DEL ESTUDIANTE " + total_est + " ==========");
                        System.out.println("TOTAL DE CALIFICACIONES: " + (total_1 + total_2));
                        System.out.println("PROMEDIO PERIODO 1: " + promedio_1);
                        System.out.println("PROMEDIO PERIODO 2: " + promedio_2);
                        System.out.println("PROMEDIO GENERAL: " + promedio_final);
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_est);
                        System.out.println("REGISTROS ESPECIALES: " + especiales_est);
                        System.out.println("MAYOR CALIFICACION: " + mayor_arr[total_est]);
                        System.out.println("MENOR CALIFICACION: " + menor_arr[total_est]);
                        System.out.println("CLASIFICACION PERIODO 1: " + clasificacion_1);
                        System.out.println("CLASIFICACION PERIODO 2: " + clasificacion_2);
                        System.out.println("CLASIFICACION GENERAL: " + clasificacion_final);
                        System.out.println("COMPARACION: " + comparacion);

                    }

                    break;

                case 2:

                    if (total_est == 0) {

                        System.out.println("No existen estudiantes registrados.");

                    } else {

                        System.out.println();
                        System.out.println("========== RESUMEN DE TODOS LOS ESTUDIANTES ==========");

                        for (i = 1; i <= total_est; i++) {

                            System.out.println();
                            System.out.println("-------- ESTUDIANTE " + i + " --------");
                            System.out.println("TOTAL DE CALIFICACIONES: " + total_arr[i]);
                            System.out.println("PROMEDIO PERIODO 1: " + promedio_1_arr[i]);
                            System.out.println("PROMEDIO PERIODO 2: " + promedio_2_arr[i]);
                            System.out.println("PROMEDIO GENERAL: " + promedio_arr[i]);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados_arr[i]);
                            System.out.println("REGISTROS ESPECIALES: " + especiales_arr[i]);
                            System.out.println("MAYOR CALIFICACION: " + mayor_arr[i]);
                            System.out.println("MENOR CALIFICACION: " + menor_arr[i]);
                            System.out.println("CLASIFICACION PERIODO 1: " + clasificacion_1_arr[i]);
                            System.out.println("CLASIFICACION PERIODO 2: " + clasificacion_2_arr[i]);
                            System.out.println("CLASIFICACION GENERAL: " + clasificacion_arr[i]);
                            System.out.println("COMPARACION: " + comparacion_arr[i]);

                        }

                        mayor_total = total_arr[1];
                        menor_total = total_arr[1];
                        est_mayor = 1;
                        est_menor = 1;

                        max_general = mayor_arr[1];
                        min_general = menor_arr[1];
                        est_max_reg = 1;
                        est_min_reg = 1;

                        mayor_promedio = promedio_arr[1];
                        menor_promedio = promedio_arr[1];
                        est_prom_mayor = 1;
                        est_prom_menor = 1;

                        for (i = 2; i <= total_est; i++) {

                            if (total_arr[i] > mayor_total) {
                                mayor_total = total_arr[i];
                                est_mayor = i;
                            }

                            if (total_arr[i] < menor_total) {
                                menor_total = total_arr[i];
                                est_menor = i;
                            }

                            if (mayor_arr[i] > max_general) {
                                max_general = mayor_arr[i];
                                est_max_reg = i;
                            }

                            if (menor_arr[i] < min_general) {
                                min_general = menor_arr[i];
                                est_min_reg = i;
                            }

                            if (promedio_arr[i] > mayor_promedio) {
                                mayor_promedio = promedio_arr[i];
                                est_prom_mayor = i;
                            }

                            if (promedio_arr[i] < menor_promedio) {
                                menor_promedio = promedio_arr[i];
                                est_prom_menor = i;
                            }

                        }


                        promedio_general = total_general / (total_est * 10.0);

                        porc_especiales = (especiales_general / (total_est * 10.0)) * 100;

                        porc_rechazados = (rechazados_general /
                                ((total_est * 10.0) + rechazados_general)) * 100;

                        System.out.println();
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE ESTUDIANTES: " + total_est);
                        System.out.println("TOTAL GENERAL DE CALIFICACIONES: " + total_general);
                        System.out.println("PROMEDIO GENERAL: " + promedio_general);
                        System.out.println("TOTAL DE REGISTROS RECHAZADOS: " + rechazados_general);
                        System.out.println("TOTAL DE REGISTROS ESPECIALES: " + especiales_general);

                        System.out.println();
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR CALIFICACION: " + max_general);
                        System.out.println("PERTENECE AL ESTUDIANTE: " + est_max_reg);
                        System.out.println("MENOR CALIFICACION: " + min_general);
                        System.out.println("PERTENECE AL ESTUDIANTE: " + est_min_reg);

                        System.out.println();
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE REGISTROS ESPECIALES: " + porc_especiales + "%");
                        System.out.println("PORCENTAJE DE REGISTROS RECHAZADOS: " + porc_rechazados + "%");

                        System.out.println();
                        System.out.println("========== CLASIFICACIONES GENERALES ==========");
                        System.out.println("EXCELENTE: " + cont_excelente);
                        System.out.println("MUY BUENO: " + cont_muy_bueno);
                        System.out.println("BUENO: " + cont_bueno);
                        System.out.println("REGULAR: " + cont_regular);
                        System.out.println("DEFICIENTE: " + cont_deficiente);

                        System.out.println();
                        System.out.println("========== COMPARACION DE TOTALES ==========");
                        System.out.println("MAYOR TOTAL: ESTUDIANTE " + est_mayor);
                        System.out.println("CANTIDAD: " + mayor_total);
                        System.out.println("MENOR TOTAL: ESTUDIANTE " + est_menor);
                        System.out.println("CANTIDAD: " + menor_total);

                        System.out.println();
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: ESTUDIANTE " + est_prom_mayor);
                        System.out.println("PROMEDIO: " + mayor_promedio);
                        System.out.println("MENOR PROMEDIO: ESTUDIANTE " + est_prom_menor);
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
                System.out.println("1) Ingresar mas estudiantes");
                System.out.println("2) Mostrar resultados y estadisticas");
                System.out.println("3) Salir");
                System.out.println("Seleccione una opcion: ");

                auxiliar = sc.nextInt();
            }

        } while (auxiliar != 3);

        System.out.println("Fin de la operacion.");

        sc.close();
    }
}
