
import java.util.Scanner;

public class Ej754_sistema_bancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0;
        int total_clientes = 0;
        int i = 0;
        int j = 0;
        int periodo = 0;
        int registro = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int rechazados_cliente = 0;
        int especiales_cliente = 0;
        int total_especiales = 0;
        int contador_registros_general = 0;
        double mayor_val = 0.0;
        double menor_val = 0.0;
        double total_procesado = 0.0;
        double total_cliente = 0.0;
        double total_general = 0.0;
        double total_validos = 0.0;
        double total_rechazados = 0.0;
        int especiales_general = 0;
        double mayor_general = 0.0;
        double menor_general = 0.0;
        int cliente_max_reg = 0;
        int cliente_min_reg = 0;
        int periodo_max_reg = 0;
        int periodo_min_reg = 0;
        double mayor_total = 0.0;
        double menor_total = 0.0;
        int cliente_mayor = 0;
        int cliente_menor = 0;
        double mayor_promedio = 0.0;
        double menor_promedio = 0.0;
        int cliente_prom_mayor = 0;
        int cliente_prom_menor = 0;
        double total_periodo1 = 0.0;
        double total_periodo2 = 0.0;
        double promedio_periodo1 = 0.0;
        double promedio_periodo2 = 0.0;
        double diferencia = 0.0;
        double promedio = 0.0;
        double promedio_final = 0.0;
        double promedio_general = 0.0;
        double porcentaje_especiales = 0.0;
        double porcentaje_rechazados = 0.0;
        int cont_muy_alto = 0;
        int cont_alto = 0;
        int cont_medio = 0;
        int cont_bajo = 0;
        int cont_muy_bajo = 0;
        int auxiliar = 1;
        double[][][] saldos = new double[1001][3][6];
        double[] total_arr = new double[1001];
        double[] rechazados_arr = new double[1001];
        double[] especiales_arr = new double[1001];
        double[] promedio_1_arr = new double[1001];
        double[] promedio_2_arr = new double[1001];
        double[] promedio_arr = new double[1001];
        double[] mayor_arr = new double[1001];
        double[] menor_arr = new double[1001];
        double[] mayor_1_arr = new double[1001];
        double[] menor_1_arr = new double[1001];
        double[] mayor_2_arr = new double[1001];
        double[] menor_2_arr = new double[1001];
        double[][] total_periodo_arr = new double[1001][3];
        double[][] promedio_periodo_arr = new double[1001][3];
        int[][] rechazados_periodo_arr = new int[1001][3];
        int[][] especiales_periodo_arr = new int[1001][3];
        String[] clasificacion_1_arr = new String[1001];
        String[] clasificacion_2_arr = new String[1001];
        String[] clasificacion_arr = new String[1001];
        String[] comparacion_arr = new String[1001];
        String clasificacion_final = "";
        String comparacion = "";
        String entrada = "";
        int[] clasificaciones = new int[6];

        while (auxiliar != 3) {
            switch (auxiliar) {
                case 1:
                    if (total_clientes == 0) {
                        System.out.println("Ingrese cuantos clientes existen: ");
                    } else {
                        System.out.println("Ingrese cuantos clientes adicionales desea ingresar: ");
                    }

                    entrada = sc.nextLine();

                    while (entrada.isEmpty()) {
                        entrada = sc.nextLine();
                    }

                    n_nuevos = Integer.parseInt(entrada);

                    while (n_nuevos <= 0 || total_clientes + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 clientes.");
                        entrada = sc.nextLine();

                        while (entrada.isEmpty()) {
                            entrada = sc.nextLine();
                        }

                        n_nuevos = Integer.parseInt(entrada);
                    }

                    for (j = 1; j <= n_nuevos; j++) {
                        total_clientes++;

                        total_cliente = 0.0;
                        rechazados_cliente = 0;
                        especiales_cliente = 0;

                        System.out.println("\n========== CLIENTE " + total_clientes + " ==========");

                        for (periodo = 1; periodo <= 2; periodo++) {
                            total_procesado = 0.0;
                            mayor_val = 0.0;
                            menor_val = 0.0;
                            cantidad_registros_validados = 0;
                            cantidad_registros_rechazados = 0;
                            total_especiales = 0;

                            System.out.println("\n========== PERIODO " + periodo + " ==========");
                            System.out.println("Ingrese los 5 registros de saldo.");
                            System.out.println("El rango permitido es de 0 a 10000 dolares.");

                            for (i = 1; i <= 5; i++) {
                                System.out.println("Ingrese el saldo del registro " + i + ": ");
                                entrada = sc.nextLine();

                                while (entrada.isEmpty()) {
                                    entrada = sc.nextLine();
                                }

                                registro = Integer.parseInt(entrada);

                                while (registro < 0 || registro > 10000) {
                                    System.out.println("ERROR: Saldo fuera del rango permitido.");
                                    cantidad_registros_rechazados++;

                                    System.out.println("Ingrese nuevamente el saldo del registro " + i + ": ");
                                    entrada = sc.nextLine();

                                    while (entrada.isEmpty()) {
                                        entrada = sc.nextLine();
                                    }

                                    registro = Integer.parseInt(entrada);
                                }

                                saldos[total_clientes][periodo][i] = registro;
                                cantidad_registros_validados++;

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

                                if (registro == 10000) {
                                    total_especiales++;
                                }

                                total_validos++;
                                contador_registros_general++;
                                total_general += registro;

                                if (contador_registros_general == 1) {
                                    mayor_general = registro;
                                    menor_general = registro;
                                    cliente_max_reg = total_clientes;
                                    cliente_min_reg = total_clientes;
                                    periodo_max_reg = periodo;
                                    periodo_min_reg = periodo;
                                } else {
                                    if (registro > mayor_general) {
                                        mayor_general = registro;
                                        cliente_max_reg = total_clientes;
                                        periodo_max_reg = periodo;
                                    }

                                    if (registro < menor_general) {
                                        menor_general = registro;
                                        cliente_min_reg = total_clientes;
                                        periodo_min_reg = periodo;
                                    }
                                }
                            }

                            promedio = total_procesado / cantidad_registros_validados;

                            if (promedio >= 8000) {
                                clasificacion_final = "Saldo muy alto";
                            } else if (promedio >= 6000) {
                                clasificacion_final = "Saldo alto";
                            } else if (promedio >= 4000) {
                                clasificacion_final = "Saldo medio";
                            } else if (promedio >= 2000) {
                                clasificacion_final = "Saldo bajo";
                            } else {
                                clasificacion_final = "Saldo muy bajo";
                            }

                            total_periodo_arr[total_clientes][periodo] = total_procesado;
                            promedio_periodo_arr[total_clientes][periodo] = promedio;
                            rechazados_periodo_arr[total_clientes][periodo] = cantidad_registros_rechazados;
                            especiales_periodo_arr[total_clientes][periodo] = total_especiales;

                            if (periodo == 1) {
                                total_periodo1 += total_procesado;
                                promedio_1_arr[total_clientes] = promedio;
                                mayor_1_arr[total_clientes] = mayor_val;
                                menor_1_arr[total_clientes] = menor_val;
                                clasificacion_1_arr[total_clientes] = clasificacion_final;
                            } else {
                                total_periodo2 += total_procesado;
                                promedio_2_arr[total_clientes] = promedio;
                                mayor_2_arr[total_clientes] = mayor_val;
                                menor_2_arr[total_clientes] = menor_val;
                                clasificacion_2_arr[total_clientes] = clasificacion_final;
                            }

                            total_cliente += total_procesado;
                            rechazados_cliente += cantidad_registros_rechazados;
                            especiales_cliente += total_especiales;

                            total_rechazados += cantidad_registros_rechazados;
                            especiales_general += total_especiales;

                            System.out.println("\n-------- RESUMEN DEL PERIODO " + periodo + " --------");
                            System.out.println("CLIENTE: " + total_clientes);

                            for (i = 1; i <= 5; i++) {
                                System.out.println("SALDO REGISTRO " + i + ": $" + saldos[total_clientes][periodo][i]);
                            }

                            System.out.println("TOTAL PROCESADO: $" + total_procesado);
                            System.out.println("REGISTROS VALIDOS: " + cantidad_registros_validados);
                            System.out.println("REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
                            System.out.println("REGISTROS ESPECIALES: " + total_especiales);
                            System.out.println("PROMEDIO: $" + promedio);
                            System.out.println("MAYOR SALDO: $" + mayor_val);
                            System.out.println("MENOR SALDO: $" + menor_val);
                            System.out.println("CLASIFICACION: " + clasificacion_final);
                        }

                        diferencia = promedio_2_arr[total_clientes] - promedio_1_arr[total_clientes];

                        if (diferencia > 0) {
                            comparacion = "Aumento de saldo";
                        } else if (diferencia < 0) {
                            comparacion = "Disminucion de saldo";
                        } else {
                            comparacion = "Saldo sin cambios";
                        }

                        promedio_final = (promedio_1_arr[total_clientes] + promedio_2_arr[total_clientes]) / 2;

                        if (promedio_final >= 8000) {
                            clasificacion_final = "Saldo muy alto";
                            cont_muy_alto++;
                            clasificaciones[1]++;
                        } else if (promedio_final >= 6000) {
                            clasificacion_final = "Saldo alto";
                            cont_alto++;
                            clasificaciones[2]++;
                        } else if (promedio_final >= 4000) {
                            clasificacion_final = "Saldo medio";
                            cont_medio++;
                            clasificaciones[3]++;
                        } else if (promedio_final >= 2000) {
                            clasificacion_final = "Saldo bajo";
                            cont_bajo++;
                            clasificaciones[4]++;
                        } else {
                            clasificacion_final = "Saldo muy bajo";
                            cont_muy_bajo++;
                            clasificaciones[5]++;
                        }

                        total_arr[total_clientes] = total_cliente;
                        rechazados_arr[total_clientes] = rechazados_cliente;
                        especiales_arr[total_clientes] = especiales_cliente;
                        promedio_arr[total_clientes] = promedio_final;
                        clasificacion_arr[total_clientes] = clasificacion_final;
                        comparacion_arr[total_clientes] = comparacion;

                        mayor_arr[total_clientes] = mayor_1_arr[total_clientes];
                        menor_arr[total_clientes] = menor_1_arr[total_clientes];

                        if (mayor_2_arr[total_clientes] > mayor_arr[total_clientes]) {
                            mayor_arr[total_clientes] = mayor_2_arr[total_clientes];
                        }

                        if (menor_2_arr[total_clientes] < menor_arr[total_clientes]) {
                            menor_arr[total_clientes] = menor_2_arr[total_clientes];
                        }

                        System.out.println("\n========== RESUMEN DEL CLIENTE " + total_clientes + " ==========");
                        System.out.println("TOTAL DE SALDOS: $" + total_cliente);
                        System.out.println("PROMEDIO PERIODO 1: $" + promedio_1_arr[total_clientes]);
                        System.out.println("PROMEDIO PERIODO 2: $" + promedio_2_arr[total_clientes]);
                        System.out.println("PROMEDIO FINAL: $" + promedio_final);
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_cliente);
                        System.out.println("REGISTROS ESPECIALES: " + especiales_cliente);
                        System.out.println("MAYOR SALDO: $" + mayor_arr[total_clientes]);
                        System.out.println("MENOR SALDO: $" + menor_arr[total_clientes]);
                        System.out.println("CLASIFICACION PERIODO 1: " + clasificacion_1_arr[total_clientes]);
                        System.out.println("CLASIFICACION PERIODO 2: " + clasificacion_2_arr[total_clientes]);
                        System.out.println("CLASIFICACION FINAL: " + clasificacion_arr[total_clientes]);
                        System.out.println("COMPARACION: " + comparacion);
                        System.out.println("DIFERENCIA ENTRE PROMEDIOS: $" + diferencia);
                    }
                    break;

                case 2:
                    if (total_clientes == 0) {
                        System.out.println("No existen clientes registrados.");
                    } else {
                        System.out.println("\n========== RESUMEN DE TODOS LOS CLIENTES ==========");

                        for (j = 1; j <= total_clientes; j++) {
                            System.out.println("\n-------- CLIENTE " + j + " --------");

                            for (periodo = 1; periodo <= 2; periodo++) {
                                System.out.println("PERIODO: " + periodo);

                                for (i = 1; i <= 5; i++) {
                                    System.out.println("SALDO REGISTRO " + i + ": $" + saldos[j][periodo][i]);
                                }

                                System.out.println("TOTAL: $" + total_periodo_arr[j][periodo]);
                                System.out.println("PROMEDIO: $" + promedio_periodo_arr[j][periodo]);
                                System.out.println("REGISTROS RECHAZADOS: " + rechazados_periodo_arr[j][periodo]);
                                System.out.println("REGISTROS ESPECIALES: " + especiales_periodo_arr[j][periodo]);

                                if (periodo == 1) {
                                    System.out.println("MAYOR SALDO: $" + mayor_1_arr[j]);
                                    System.out.println("MENOR SALDO: $" + menor_1_arr[j]);
                                    System.out.println("CLASIFICACION: " + clasificacion_1_arr[j]);
                                } else {
                                    System.out.println("MAYOR SALDO: $" + mayor_2_arr[j]);
                                    System.out.println("MENOR SALDO: $" + menor_2_arr[j]);
                                    System.out.println("CLASIFICACION: " + clasificacion_2_arr[j]);
                                }
                            }

                            System.out.println("TOTAL DEL CLIENTE: $" + total_arr[j]);
                            System.out.println("PROMEDIO FINAL: $" + promedio_arr[j]);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados_arr[j]);
                            System.out.println("REGISTROS ESPECIALES: " + especiales_arr[j]);
                            System.out.println("MAYOR SALDO: $" + mayor_arr[j]);
                            System.out.println("MENOR SALDO: $" + menor_arr[j]);
                            System.out.println("CLASIFICACION FINAL: " + clasificacion_arr[j]);
                            System.out.println("COMPARACION: " + comparacion_arr[j]);

                            diferencia = promedio_2_arr[j] - promedio_1_arr[j];
                            System.out.println("DIFERENCIA ENTRE PERIODOS: $" + diferencia);
                        }

                        mayor_total = total_arr[1];
                        menor_total = total_arr[1];
                        cliente_mayor = 1;
                        cliente_menor = 1;

                        mayor_promedio = promedio_arr[1];
                        menor_promedio = promedio_arr[1];
                        cliente_prom_mayor = 1;
                        cliente_prom_menor = 1;

                        for (i = 2; i <= total_clientes; i++) {
                            if (total_arr[i] > mayor_total) {
                                mayor_total = total_arr[i];
                                cliente_mayor = i;
                            }

                            if (total_arr[i] < menor_total) {
                                menor_total = total_arr[i];
                                cliente_menor = i;
                            }

                            if (promedio_arr[i] > mayor_promedio) {
                                mayor_promedio = promedio_arr[i];
                                cliente_prom_mayor = i;
                            }

                            if (promedio_arr[i] < menor_promedio) {
                                menor_promedio = promedio_arr[i];
                                cliente_prom_menor = i;
                            }
                        }

                        promedio_general = total_general / total_validos;
                        porcentaje_especiales = (especiales_general * 100) / total_validos;

                        if (total_validos + total_rechazados > 0) {
                            porcentaje_rechazados = (total_rechazados * 100) / (total_validos + total_rechazados);
                        } else {
                            porcentaje_rechazados = 0;
                        }

                        promedio_periodo1 = total_periodo1 / (total_clientes * 5);
                        promedio_periodo2 = total_periodo2 / (total_clientes * 5);

                        System.out.println("\n========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE CLIENTES: " + total_clientes);
                        System.out.println("TOTAL GENERAL DE SALDOS: $" + total_general);
                        System.out.println("TOTAL DE REGISTROS VALIDOS: " + total_validos);
                        System.out.println("TOTAL DE REGISTROS RECHAZADOS: " + total_rechazados);
                        System.out.println("TOTAL DE REGISTROS ESPECIALES: " + especiales_general);
                        System.out.println("PROMEDIO GENERAL: $" + promedio_general);

                        System.out.println("\n========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR SALDO GENERAL: $" + mayor_general);
                        System.out.println("PERTENECE AL CLIENTE: " + cliente_max_reg);
                        System.out.println("PERIODO: " + periodo_max_reg);
                        System.out.println("MENOR SALDO GENERAL: $" + menor_general);
                        System.out.println("PERTENECE AL CLIENTE: " + cliente_min_reg);
                        System.out.println("PERIODO: " + periodo_min_reg);

                        System.out.println("\n========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE REGISTROS ESPECIALES: " + porcentaje_especiales + "%");
                        System.out.println("PORCENTAJE DE REGISTROS RECHAZADOS: " + porcentaje_rechazados + "%");

                        System.out.println("\n========== CLASIFICACIONES GENERALES ==========");
                        System.out.println("SALDO MUY ALTO: " + cont_muy_alto);
                        System.out.println("SALDO ALTO: " + cont_alto);
                        System.out.println("SALDO MEDIO: " + cont_medio);
                        System.out.println("SALDO BAJO: " + cont_bajo);
                        System.out.println("SALDO MUY BAJO: " + cont_muy_bajo);

                        System.out.println("\n========== COMPARACION ENTRE CLIENTES ==========");
                        System.out.println("CLIENTE CON MAYOR TOTAL: " + cliente_mayor);
                        System.out.println("TOTAL: $" + mayor_total);
                        System.out.println("CLIENTE CON MENOR TOTAL: " + cliente_menor);
                        System.out.println("TOTAL: $" + menor_total);

                        System.out.println("\n========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("CLIENTE CON MAYOR PROMEDIO: " + cliente_prom_mayor);
                        System.out.println("PROMEDIO: $" + mayor_promedio);
                        System.out.println("CLIENTE CON MENOR PROMEDIO: " + cliente_prom_menor);
                        System.out.println("PROMEDIO: $" + menor_promedio);

                        System.out.println("\n========== COMPARACION ENTRE PERIODOS ==========");
                        System.out.println("TOTAL PERIODO 1: $" + total_periodo1);
                        System.out.println("PROMEDIO PERIODO 1: $" + promedio_periodo1);
                        System.out.println("TOTAL PERIODO 2: $" + total_periodo2);
                        System.out.println("PROMEDIO PERIODO 2: $" + promedio_periodo2);

                        diferencia = promedio_periodo2 - promedio_periodo1;
                        System.out.println("DIFERENCIA GENERAL: $" + diferencia);

                        if (diferencia > 0) {
                            System.out.println("RESULTADO: Los saldos aumentaron.");
                        } else if (diferencia < 0) {
                            System.out.println("RESULTADO: Los saldos disminuyeron.");
                        } else {
                            System.out.println("RESULTADO: Los saldos se mantuvieron.");
                        }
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
                System.out.println("\n========== MENU PRINCIPAL ==========");
                System.out.println("1) Ingresar mas clientes");
                System.out.println("2) Mostrar resultados y estadisticas");
                System.out.println("3) Salir");
                System.out.println("Seleccione una opcion: ");
                auxiliar = sc.nextInt();
                sc.nextLine();
            }
        }

        System.out.println("Fin de la operacion.");
        sc.close();
    }
}
