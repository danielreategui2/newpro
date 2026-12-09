
import java.util.Scanner;

public class Ej755_control_produccion_industrial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0, total_op = 0, i = 0, j = 0, periodo = 0, registro = 0;
        int validados = 0, rechazados = 0, especiales = 0;
        int total_procesado = 0, total_1 = 0, total_2 = 0;
        int mayor_val = 0, menor_val = 0, auxiliar = 0;
        int total_general = 0, validados_general = 0, rechazados_general = 0;
        int especiales_general = 0, mayor_general = 0, menor_general = 0;
        int op_mayor = 0, op_menor = 0, mayor_total = 0, menor_total = 0;
        int cont_excelente = 0, cont_muy_bueno = 0, cont_bueno = 0;
        int cont_regular = 0, cont_deficiente = 0;

        float promedio = 0.0f, promedio_1 = 0.0f, promedio_2 = 0.0f;
        float promedio_final = 0.0f, promedio_general = 0.0f;
        float mayor_promedio = 0.0f, menor_promedio = 0.0f;
        float porc_especiales = 0.0f, porc_rechazados = 0.0f, diferencia = 0.0f;

        String comparacion = "", clasificacion_final = "";
        String clasificacion_1 = "", clasificacion_2 = "", entrada = "";

        float[][][] produccion = new float[1001][3][6];
        float[][] total_periodo = new float[1001][3];
        float[][] promedio_periodo = new float[1001][3];
        float[][] mayor_periodo = new float[1001][3];
        float[][] menor_periodo = new float[1001][3];
        int[][] rechazados_periodo = new int[1001][3];
        int[][] especiales_periodo = new int[1001][3];
        String[][] clasificacion_periodo = new String[1001][3];

        total_op = 0;
        total_general = 0;
        validados_general = 0;
        rechazados_general = 0;
        especiales_general = 0;

        cont_excelente = 0;
        cont_muy_bueno = 0;
        cont_bueno = 0;
        cont_regular = 0;
        cont_deficiente = 0;

        auxiliar = 1;

        do {
            switch (auxiliar) {
                case 1:
                    if (total_op == 0) {
                        System.out.println("Ingrese cuantos operarios existen: ");
                    } else {
                        System.out.println("Ingrese cuantos operarios adicionales desea ingresar: ");
                    }

                    do {
                        entrada = sc.nextLine();
                    } while (entrada.isEmpty());

                    n_nuevos = Integer.parseInt(entrada);

                    while (n_nuevos <= 0 || total_op + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 operarios.");
                        entrada = sc.nextLine();
                        n_nuevos = Integer.parseInt(entrada);
                    }

                    for (j = 1; j <= n_nuevos; j++) {
                        total_op = total_op + 1;
                        total_1 = 0;
                        total_2 = 0;
                        rechazados = 0;
                        especiales = 0;

                        System.out.println("");
                        System.out.println("========== OPERARIO " + total_op + " ==========");

                        for (periodo = 1; periodo <= 2; periodo++) {
                            total_procesado = 0;
                            mayor_val = 0;
                            menor_val = 0;
                            validados = 0;
                            rechazados_periodo[total_op][periodo] = 0;
                            especiales_periodo[total_op][periodo] = 0;

                            System.out.println("");
                            System.out.println("========== PERIODO " + periodo + " ==========");
                            System.out.println("Ingrese los 5 registros de produccion.");
                            System.out.println("Rango permitido: 10 a 2000 unidades.");

                            for (i = 1; i <= 5; i++) {
                                do {
                                    System.out.println("Ingrese la produccion del registro " + i + ": ");
                                    entrada = sc.nextLine();
                                } while (entrada.isEmpty());

                                registro = Integer.parseInt(entrada);

                                while (registro < 10 || registro > 2000) {
                                    System.out.println("ERROR: Valor fuera del rango permitido.");
                                    rechazados_periodo[total_op][periodo]++;

                                    do {
                                        System.out.println("Ingrese nuevamente el registro " + i + ": ");
                                        entrada = sc.nextLine();
                                    } while (entrada.isEmpty());

                                    registro = Integer.parseInt(entrada);
                                }

                                produccion[total_op][periodo][i] = registro;
                                validados++;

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

                                total_procesado += registro;

                                if (registro == 2000) {
                                    especiales_periodo[total_op][periodo]++;
                                }
                            }

                            promedio = total_procesado / (float) validados;

                            if (promedio >= 1600) {
                                clasificacion_final = "Produccion excelente";
                            } else {
                                if (promedio >= 1200) {
                                    clasificacion_final = "Produccion muy buena";
                                } else {
                                    if (promedio >= 800) {
                                        clasificacion_final = "Produccion buena";
                                    } else {
                                        if (promedio >= 400) {
                                            clasificacion_final = "Produccion regular";
                                        } else {
                                            clasificacion_final = "Produccion deficiente";
                                        }
                                    }
                                }
                            }

                            total_periodo[total_op][periodo] = total_procesado;
                            promedio_periodo[total_op][periodo] = promedio;
                            mayor_periodo[total_op][periodo] = mayor_val;
                            menor_periodo[total_op][periodo] = menor_val;
                            clasificacion_periodo[total_op][periodo] = clasificacion_final;

                            rechazados += rechazados_periodo[total_op][periodo];
                            especiales += especiales_periodo[total_op][periodo];

                            validados_general += validados;
                            rechazados_general += rechazados_periodo[total_op][periodo];
                            especiales_general += especiales_periodo[total_op][periodo];
                            total_general += total_procesado;

                            if (periodo == 1) {
                                total_1 = total_procesado;
                                promedio_1 = promedio;
                                clasificacion_1 = clasificacion_final;
                            } else {
                                total_2 = total_procesado;
                                promedio_2 = promedio;
                                clasificacion_2 = clasificacion_final;
                            }

                            System.out.println("");
                            System.out.println("-------- RESUMEN DEL PERIODO " + periodo + " --------");
                            System.out.println("TOTAL PROCESADO: " + total_procesado);
                            System.out.println("REGISTROS VALIDOS: " + validados);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados_periodo[total_op][periodo]);
                            System.out.println("REGISTROS ESPECIALES: " + especiales_periodo[total_op][periodo]);
                            System.out.println("PROMEDIO: " + promedio);
                            System.out.println("MAYOR PRODUCCION: " + mayor_val);
                            System.out.println("MENOR PRODUCCION: " + menor_val);
                            System.out.println("CLASIFICACION: " + clasificacion_final);
                        }

                        promedio_final = (promedio_1 + promedio_2) / 2.0f;
                        diferencia = total_2 - total_1;

                        if (promedio_2 > promedio_1) {
                            comparacion = "La produccion aumento";
                        } else {
                            if (promedio_2 < promedio_1) {
                                comparacion = "La produccion disminuyo";
                            } else {
                                comparacion = "La produccion se mantuvo";
                            }
                        }

                        if (promedio_final >= 1600) {
                            clasificacion_final = "Produccion excelente";
                            cont_excelente++;
                        } else {
                            if (promedio_final >= 1200) {
                                clasificacion_final = "Produccion muy buena";
                                cont_muy_bueno++;
                            } else {
                                if (promedio_final >= 800) {
                                    clasificacion_final = "Produccion buena";
                                    cont_bueno++;
                                } else {
                                    if (promedio_final >= 400) {
                                        clasificacion_final = "Produccion regular";
                                        cont_regular++;
                                    } else {
                                        clasificacion_final = "Produccion deficiente";
                                        cont_deficiente++;
                                    }
                                }
                            }
                        }

                        System.out.println("");
                        System.out.println("========== COMPARACION DE PERIODOS ==========");
                        System.out.println("TOTAL PERIODO 1: " + total_1);
                        System.out.println("TOTAL PERIODO 2: " + total_2);
                        System.out.println("DIFERENCIA: " + diferencia);
                        System.out.println("COMPARACION: " + comparacion);

                        System.out.println("");
                        System.out.println("========== RESUMEN DEL OPERARIO " + total_op + " ==========");
                        System.out.println("TOTAL PRODUCIDO: " + (total_1 + total_2));
                        System.out.println("PROMEDIO PERIODO 1: " + promedio_1);
                        System.out.println("PROMEDIO PERIODO 2: " + promedio_2);
                        System.out.println("PROMEDIO GENERAL: " + promedio_final);
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados);
                        System.out.println("REGISTROS ESPECIALES: " + especiales);
                        System.out.println("CLASIFICACION PERIODO 1: " + clasificacion_1);
                        System.out.println("CLASIFICACION PERIODO 2: " + clasificacion_2);
                        System.out.println("CLASIFICACION FINAL: " + clasificacion_final);
                        System.out.println("COMPARACION: " + comparacion);
                    }
                    break;

                case 2:
                    if (total_op == 0) {
                        System.out.println("No existen operarios registrados.");
                    } else {
                        System.out.println("");
                        System.out.println("========== INFORME GENERAL ==========");

                        for (i = 1; i <= total_op; i++) {
                            System.out.println("");
                            System.out.println("-------- OPERARIO " + i + " --------");

                            for (periodo = 1; periodo <= 2; periodo++) {
                                System.out.println("PERIODO: " + periodo);

                                for (j = 1; j <= 5; j++) {
                                    System.out.println("REGISTRO " + j + ": " + produccion[i][periodo][j]);
                                }

                                System.out.println("TOTAL: " + total_periodo[i][periodo]);
                                System.out.println("PROMEDIO: " + promedio_periodo[i][periodo]);
                                System.out.println("MAYOR PRODUCCION: " + mayor_periodo[i][periodo]);
                                System.out.println("MENOR PRODUCCION: " + menor_periodo[i][periodo]);
                                System.out.println("RECHAZADOS: " + rechazados_periodo[i][periodo]);
                                System.out.println("ESPECIALES: " + especiales_periodo[i][periodo]);
                                System.out.println("CLASIFICACION: " + clasificacion_periodo[i][periodo]);
                            }

                            System.out.println("TOTAL DEL OPERARIO: " + (total_periodo[i][1] + total_periodo[i][2]));

                            if (promedio_periodo[i][2] > promedio_periodo[i][1]) {
                                System.out.println("COMPARACION: Aumento de produccion");
                            } else {
                                if (promedio_periodo[i][2] < promedio_periodo[i][1]) {
                                    System.out.println("COMPARACION: Disminucion de produccion");
                                } else {
                                    System.out.println("COMPARACION: Produccion igual");
                                }
                            }
                        }

                        mayor_general = (int) mayor_periodo[1][1];
                        menor_general = (int) menor_periodo[1][1];
                        mayor_total = (int) (total_periodo[1][1] + total_periodo[1][2]);
                        menor_total = mayor_total;
                        op_mayor = 1;
                        op_menor = 1;
                        mayor_promedio = (promedio_periodo[1][1] + promedio_periodo[1][2]) / 2.0f;
                        menor_promedio = mayor_promedio;

                        for (i = 1; i <= total_op; i++) {
                            for (periodo = 1; periodo <= 2; periodo++) {
                                if (mayor_periodo[i][periodo] > mayor_general) {
                                    mayor_general = (int) mayor_periodo[i][periodo];
                                }

                                if (menor_periodo[i][periodo] < menor_general) {
                                    menor_general = (int) menor_periodo[i][periodo];
                                }
                            }

                            auxiliar = (int) (total_periodo[i][1] + total_periodo[i][2]);

                            if (auxiliar > mayor_total) {
                                mayor_total = auxiliar;
                                op_mayor = i;
                            }

                            if (auxiliar < menor_total) {
                                menor_total = auxiliar;
                                op_menor = i;
                            }

                            promedio_final = (promedio_periodo[i][1] + promedio_periodo[i][2]) / 2.0f;

                            if (promedio_final > mayor_promedio) {
                                mayor_promedio = promedio_final;
                            }

                            if (promedio_final < menor_promedio) {
                                menor_promedio = promedio_final;
                            }
                        }

                        promedio_general = total_general / (float) validados_general;

                        porc_especiales = (especiales_general * 100.0f) / validados_general;
                        porc_rechazados = (rechazados_general * 100.0f) / (validados_general + rechazados_general);

                        System.out.println("");
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE OPERARIOS: " + total_op);
                        System.out.println("TOTAL GENERAL PRODUCIDO: " + total_general);
                        System.out.println("PROMEDIO GENERAL: " + promedio_general);
                        System.out.println("REGISTROS VALIDOS: " + validados_general);
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_general);
                        System.out.println("REGISTROS ESPECIALES: " + especiales_general);

                        System.out.println("");
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR PRODUCCION: " + mayor_general);
                        System.out.println("MENOR PRODUCCION: " + menor_general);

                        System.out.println("");
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE ESPECIALES: " + porc_especiales + "%");
                        System.out.println("PORCENTAJE DE RECHAZADOS: " + porc_rechazados + "%");

                        System.out.println("");
                        System.out.println("========== CLASIFICACIONES ==========");
                        System.out.println("PRODUCCION EXCELENTE: " + cont_excelente);
                        System.out.println("PRODUCCION MUY BUENA: " + cont_muy_bueno);
                        System.out.println("PRODUCCION BUENA: " + cont_bueno);
                        System.out.println("PRODUCCION REGULAR: " + cont_regular);
                        System.out.println("PRODUCCION DEFICIENTE: " + cont_deficiente);

                        System.out.println("");
                        System.out.println("========== COMPARACION DE OPERARIOS ==========");
                        System.out.println("MAYOR PRODUCCION: OPERARIO " + op_mayor);
                        System.out.println("TOTAL: " + mayor_total);
                        System.out.println("MENOR PRODUCCION: OPERARIO " + op_menor);
                        System.out.println("TOTAL: " + menor_total);

                        System.out.println("");
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: " + mayor_promedio);
                        System.out.println("MENOR PROMEDIO: " + menor_promedio);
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
                System.out.println("");
                System.out.println("========== MENU PRINCIPAL ==========");
                System.out.println("1) Ingresar mas operarios");
                System.out.println("2) Consultar resultados");
                System.out.println("3) Salir");
                System.out.println("Seleccione una opcion: ");
                entrada = sc.nextLine();
                auxiliar = Integer.parseInt(entrada);
            }
        } while (auxiliar != 3);

        System.out.println("Fin de la operacion.");
        sc.close();
    }
}
