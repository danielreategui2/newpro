
import java.util.Scanner;

public class Ej756_sistema_transporte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0, total_cond = 0, i = 0, j = 0, periodo = 0, registro = 0;
        int total_procesado = 0, validados = 0, rechazados = 0;
        int mayor_val = 0, menor_val = 0, especiales = 0;
        int rechazados_cond = 0, especiales_cond = 0;
        int validados_general = 0, rechazados_general = 0, especiales_general = 0;
        int total_general = 0, total_1 = 0, total_2 = 0;
        int mayor_general = 0, menor_general = 0;
        int cond_mayor = 0, cond_menor = 0;
        int mayor_total = 0, menor_total = 0;
        int cond_total_mayor = 0, cond_total_menor = 0;
        int cont_muy_alta = 0, cont_alta = 0, cont_moderada = 0;
        int cont_baja = 0, cont_muy_baja = 0;
        int cond_prom_mayor = 0, cond_prom_menor = 0;
        int opcion_ = 0;

        float mayor_prom = 0.0f, menor_prom = 0.0f;
        float promedio = 0.0f, promedio_general = 0.0f;
        float promedio_1 = 0.0f, promedio_2 = 0.0f;
        float promedio_final = 0.0f, diferencia = 0.0f;
        float porc_especiales = 0.0f, porc_rechazados = 0.0f;

        String clasificacion = "", clasificacion_final = "";
        String comparacion = "", entrada = "";

        int[][][] distancia = new int[1001][3][6];
        int[][] total_periodo = new int[1001][3];
        int[][] mayor_periodo = new int[1001][3];
        int[][] menor_periodo = new int[1001][3];
        int[][] rechazados_periodo = new int[1001][3];
        int[][] especiales_periodo = new int[1001][3];
        int[][] clasificaciones = new int[1001][3];

        int[] total_cond_arr = new int[1001];
        int[] rechazados_arr = new int[1001];
        int[] especiales_arr = new int[1001];
        int[] mayor_arr = new int[1001];
        int[] menor_arr = new int[1001];

        total_cond = 0;
        total_general = 0;
        validados_general = 0;
        rechazados_general = 0;
        especiales_general = 0;

        cont_muy_alta = 0;
        cont_alta = 0;
        cont_moderada = 0;
        cont_baja = 0;
        cont_muy_baja = 0;

        opcion_ = 1;

        do {
            switch (opcion_) {
                case 1:
                    if (total_cond == 0) {
                        System.out.println("Ingrese cuantos conductores existen: ");
                    } else {
                        System.out.println("Ingrese cuantos conductores adicionales desea ingresar: ");
                    }

                    do {
                        entrada = sc.nextLine();
                    } while (entrada.isEmpty());

                    n_nuevos = Integer.parseInt(entrada);

                    while (n_nuevos <= 0 || total_cond + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 conductores.");
                        entrada = sc.nextLine();
                        n_nuevos = Integer.parseInt(entrada);
                    }

                    for (j = 1; j <= n_nuevos; j++) {
                        total_cond++;

                        total_1 = 0;
                        total_2 = 0;
                        rechazados_cond = 0;
                        especiales_cond = 0;

                        System.out.println("");
                        System.out.println("========== CONDUCTOR " + total_cond + " ==========");

                        for (periodo = 1; periodo <= 2; periodo++) {
                            total_procesado = 0;
                            mayor_val = 0;
                            menor_val = 0;
                            validados = 0;
                            rechazados = 0;
                            especiales = 0;

                            System.out.println("");
                            System.out.println("========== PERIODO " + periodo + " ==========");
                            System.out.println("Ingrese las 5 distancias recorridas.");
                            System.out.println("Rango permitido: 1 a 500 kilometros.");

                            for (i = 1; i <= 5; i++) {
                                do {
                                    System.out.println("Ingrese la distancia del registro " + i + ": ");
                                    entrada = sc.nextLine();
                                } while (entrada.isEmpty());

                                registro = Integer.parseInt(entrada);

                                while (registro < 1 || registro > 500) {
                                    System.out.println("ERROR: Distancia fuera del rango.");
                                    rechazados++;

                                    do {
                                        System.out.println("Ingrese nuevamente el registro " + i + ": ");
                                        entrada = sc.nextLine();
                                    } while (entrada.isEmpty());

                                    registro = Integer.parseInt(entrada);
                                }

                                distancia[total_cond][periodo][i] = registro;

                                validados++;
                                total_procesado += registro;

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

                                if (registro == 500) {
                                    especiales++;
                                }
                            }

                            promedio = total_procesado / (float) validados;

                            if (promedio >= 400) {
                                clasificacion = "Distancia muy alta";
                                clasificaciones[total_cond][periodo] = 1;
                            } else {
                                if (promedio >= 300) {
                                    clasificacion = "Distancia alta";
                                    clasificaciones[total_cond][periodo] = 2;
                                } else {
                                    if (promedio >= 200) {
                                        clasificacion = "Distancia moderada";
                                        clasificaciones[total_cond][periodo] = 3;
                                    } else {
                                        if (promedio >= 100) {
                                            clasificacion = "Distancia baja";
                                            clasificaciones[total_cond][periodo] = 4;
                                        } else {
                                            clasificacion = "Distancia muy baja";
                                            clasificaciones[total_cond][periodo] = 5;
                                        }
                                    }
                                }
                            }

                            total_periodo[total_cond][periodo] = total_procesado;
                            mayor_periodo[total_cond][periodo] = mayor_val;
                            menor_periodo[total_cond][periodo] = menor_val;
                            rechazados_periodo[total_cond][periodo] = rechazados;
                            especiales_periodo[total_cond][periodo] = especiales;

                            if (periodo == 1) {
                                total_1 = total_procesado;
                                promedio_1 = promedio;
                            } else {
                                total_2 = total_procesado;
                                promedio_2 = promedio;
                            }

                            rechazados_cond += rechazados;
                            especiales_cond += especiales;

                            total_general += total_procesado;
                            validados_general += validados;
                            rechazados_general += rechazados;
                            especiales_general += especiales;

                            switch (clasificaciones[total_cond][periodo]) {
                                case 1:
                                    cont_muy_alta++;
                                    break;
                                case 2:
                                    cont_alta++;
                                    break;
                                case 3:
                                    cont_moderada++;
                                    break;
                                case 4:
                                    cont_baja++;
                                    break;
                                case 5:
                                    cont_muy_baja++;
                                    break;
                            }

                            System.out.println("");
                            System.out.println("-------- RESUMEN DEL PERIODO " + periodo + " --------");

                            for (i = 1; i <= 5; i++) {
                                System.out.println("REGISTRO " + i + ": " + distancia[total_cond][periodo][i] + " km");
                            }

                            System.out.println("TOTAL RECORRIDO: " + total_procesado + " km");
                            System.out.println("REGISTROS VALIDOS: " + validados);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados);
                            System.out.println("REGISTROS ESPECIALES: " + especiales);
                            System.out.println("PROMEDIO: " + promedio + " km");
                            System.out.println("MAYOR DISTANCIA: " + mayor_val + " km");
                            System.out.println("MENOR DISTANCIA: " + menor_val + " km");
                            System.out.println("CLASIFICACION: " + clasificacion);
                        }

                        promedio_final = (promedio_1 + promedio_2) / 2.0f;
                        diferencia = total_2 - total_1;

                        if (total_2 > total_1) {
                            comparacion = "Aumento la distancia recorrida";
                        } else {
                            if (total_2 < total_1) {
                                comparacion = "Disminuyo la distancia recorrida";
                            } else {
                                comparacion = "Mantuvo la misma distancia";
                            }
                        }

                        if (promedio_final >= 400) {
                            clasificacion_final = "Distancia muy alta";
                        } else {
                            if (promedio_final >= 300) {
                                clasificacion_final = "Distancia alta";
                            } else {
                                if (promedio_final >= 200) {
                                    clasificacion_final = "Distancia moderada";
                                } else {
                                    if (promedio_final >= 100) {
                                        clasificacion_final = "Distancia baja";
                                    } else {
                                        clasificacion_final = "Distancia muy baja";
                                    }
                                }
                            }
                        }

                        total_cond_arr[total_cond] = total_1 + total_2;
                        rechazados_arr[total_cond] = rechazados_cond;
                        especiales_arr[total_cond] = especiales_cond;

                        mayor_arr[total_cond] = mayor_periodo[total_cond][1];
                        menor_arr[total_cond] = menor_periodo[total_cond][1];

                        if (mayor_periodo[total_cond][2] > mayor_arr[total_cond]) {
                            mayor_arr[total_cond] = mayor_periodo[total_cond][2];
                        }

                        if (menor_periodo[total_cond][2] < menor_arr[total_cond]) {
                            menor_arr[total_cond] = menor_periodo[total_cond][2];
                        }

                        System.out.println("");
                        System.out.println("========== COMPARACION DE PERIODOS ==========");
                        System.out.println("TOTAL PERIODO 1: " + total_1 + " km");
                        System.out.println("TOTAL PERIODO 2: " + total_2 + " km");
                        System.out.println("DIFERENCIA: " + diferencia + " km");
                        System.out.println("COMPARACION: " + comparacion);

                        System.out.println("");
                        System.out.println("========== RESUMEN DEL CONDUCTOR " + total_cond + " ==========");
                        System.out.println("TOTAL RECORRIDO: " + total_cond_arr[total_cond] + " km");
                        System.out.println("PROMEDIO GENERAL: " + promedio_final + " km");
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_cond);
                        System.out.println("REGISTROS ESPECIALES: " + especiales_cond);
                        System.out.println("MAYOR DISTANCIA: " + mayor_arr[total_cond] + " km");
                        System.out.println("MENOR DISTANCIA: " + menor_arr[total_cond] + " km");
                        System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
                    }
                    break;

                case 2:
                    if (total_cond == 0) {
                        System.out.println("No existen conductores registrados.");
                    } else {
                        System.out.println("");
                        System.out.println("========== INFORME GENERAL ==========");

                        for (i = 1; i <= total_cond; i++) {
                            System.out.println("");
                            System.out.println("========== CONDUCTOR " + i + " ==========");

                            for (periodo = 1; periodo <= 2; periodo++) {
                                System.out.println("");
                                System.out.println("PERIODO: " + periodo);

                                for (j = 1; j <= 5; j++) {
                                    System.out.println("REGISTRO " + j + ": " + distancia[i][periodo][j] + " km");
                                }

                                System.out.println("TOTAL: " + total_periodo[i][periodo] + " km");
                                System.out.println("PROMEDIO: " + total_periodo[i][periodo] / 5.0f);
                                System.out.println("MAYOR DISTANCIA: " + mayor_periodo[i][periodo]);
                                System.out.println("MENOR DISTANCIA: " + menor_periodo[i][periodo]);
                                System.out.println("RECHAZADOS: " + rechazados_periodo[i][periodo]);
                                System.out.println("ESPECIALES: " + especiales_periodo[i][periodo]);

                                switch (clasificaciones[i][periodo]) {
                                    case 1:
                                        clasificacion = "Distancia muy alta";
                                        break;
                                    case 2:
                                        clasificacion = "Distancia alta";
                                        break;
                                    case 3:
                                        clasificacion = "Distancia moderada";
                                        break;
                                    case 4:
                                        clasificacion = "Distancia baja";
                                        break;
                                    case 5:
                                        clasificacion = "Distancia muy baja";
                                        break;
                                }

                                System.out.println("CLASIFICACION: " + clasificacion);
                            }

                            System.out.println("");
                            System.out.println("TOTAL DEL CONDUCTOR: " + total_cond_arr[i]);
                            System.out.println("PROMEDIO GENERAL: " + total_cond_arr[i] / 10.0f);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados_arr[i]);
                            System.out.println("REGISTROS ESPECIALES: " + especiales_arr[i]);
                            System.out.println("MAYOR DISTANCIA: " + mayor_arr[i]);
                            System.out.println("MENOR DISTANCIA: " + menor_arr[i]);

                            if (total_periodo[i][2] > total_periodo[i][1]) {
                                System.out.println("COMPARACION: Aumento de distancia");
                            } else {
                                if (total_periodo[i][2] < total_periodo[i][1]) {
                                    System.out.println("COMPARACION: Disminucion de distancia");
                                } else {
                                    System.out.println("COMPARACION: Distancias iguales");
                                }
                            }
                        }

                        mayor_general = mayor_arr[1];
                        menor_general = menor_arr[1];
                        cond_mayor = 1;
                        cond_menor = 1;

                        mayor_total = total_cond_arr[1];
                        menor_total = total_cond_arr[1];
                        cond_total_mayor = 1;
                        cond_total_menor = 1;

                        mayor_prom = total_cond_arr[1] / 10.0f;
                        menor_prom = total_cond_arr[1] / 10.0f;
                        cond_prom_mayor = 1;
                        cond_prom_menor = 1;

                        for (i = 2; i <= total_cond; i++) {
                            if (mayor_arr[i] > mayor_general) {
                                mayor_general = mayor_arr[i];
                                cond_mayor = i;
                            }

                            if (menor_arr[i] < menor_general) {
                                menor_general = menor_arr[i];
                                cond_menor = i;
                            }

                            if (total_cond_arr[i] > mayor_total) {
                                mayor_total = total_cond_arr[i];
                                cond_total_mayor = i;
                            }

                            if (total_cond_arr[i] < menor_total) {
                                menor_total = total_cond_arr[i];
                                cond_total_menor = i;
                            }

                            if (total_cond_arr[i] / 10.0f > mayor_prom) {
                                mayor_prom = total_cond_arr[i] / 10.0f;
                                cond_prom_mayor = i;
                            }

                            if (total_cond_arr[i] / 10.0f < menor_prom) {
                                menor_prom = total_cond_arr[i] / 10.0f;
                                cond_prom_menor = i;
                            }
                        }

                        promedio_general = total_general / (float) validados_general;
                        porc_especiales = (especiales_general * 100.0f) / validados_general;
                        porc_rechazados = (rechazados_general * 100.0f) / (validados_general + rechazados_general);

                        System.out.println("");
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE CONDUCTORES: " + total_cond);
                        System.out.println("TOTAL GENERAL RECORRIDO: " + total_general + " km");
                        System.out.println("PROMEDIO GENERAL: " + promedio_general + " km");
                        System.out.println("REGISTROS VALIDOS: " + validados_general);
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_general);
                        System.out.println("REGISTROS ESPECIALES: " + especiales_general);

                        System.out.println("");
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR DISTANCIA: " + mayor_general + " km");
                        System.out.println("PERTENECE AL CONDUCTOR: " + cond_mayor);
                        System.out.println("MENOR DISTANCIA: " + menor_general + " km");
                        System.out.println("PERTENECE AL CONDUCTOR: " + cond_menor);

                        System.out.println("");
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE ESPECIALES: " + porc_especiales + "%");
                        System.out.println("PORCENTAJE DE RECHAZADOS: " + porc_rechazados + "%");

                        System.out.println("");
                        System.out.println("========== CLASIFICACIONES ==========");
                        System.out.println("DISTANCIA MUY ALTA: " + cont_muy_alta);
                        System.out.println("DISTANCIA ALTA: " + cont_alta);
                        System.out.println("DISTANCIA MODERADA: " + cont_moderada);
                        System.out.println("DISTANCIA BAJA: " + cont_baja);
                        System.out.println("DISTANCIA MUY BAJA: " + cont_muy_baja);

                        System.out.println("");
                        System.out.println("========== COMPARACION DE TOTALES ==========");
                        System.out.println("MAYOR TOTAL: CONDUCTOR " + cond_total_mayor);
                        System.out.println("DISTANCIA: " + mayor_total + " km");
                        System.out.println("MENOR TOTAL: CONDUCTOR " + cond_total_menor);
                        System.out.println("DISTANCIA: " + menor_total + " km");

                        System.out.println("");
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: CONDUCTOR " + cond_prom_mayor);
                        System.out.println("PROMEDIO: " + mayor_prom + " km");
                        System.out.println("MENOR PROMEDIO: CONDUCTOR " + cond_prom_menor);
                        System.out.println("PROMEDIO: " + menor_prom + " km");
                    }
                    break;

                case 3:
                    System.out.println("Operacion finalizada.");
                    break;

                default:
                    System.out.println("ERROR: Opcion no valida.");
                    break;
            }

            if (opcion_ != 3) {
                System.out.println("");
                System.out.println("========== MENU PRINCIPAL ==========");
                System.out.println("1) Ingresar mas conductores");
                System.out.println("2) Mostrar informes y estadisticas");
                System.out.println("3) Salir");
                System.out.println("Seleccione una opcion: ");
                entrada = sc.nextLine();
                opcion_ = Integer.parseInt(entrada);
            }
        } while (opcion_ != 3);

        System.out.println("Fin de la operacion.");
        sc.close();
    }
}
