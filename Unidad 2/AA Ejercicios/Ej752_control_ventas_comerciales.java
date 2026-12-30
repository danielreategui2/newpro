
import java.util.Scanner;

public class Ej752_control_ventas_comerciales {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n_vendedores = 0;
        int i = 0;
        int j = 0;
        int registro = 0;
        int contador_vendedores = 0;
        int periodo = 0;
        int opc = 0;
        int total_procesado = 0;
        int cantidad_registros_validados = 0;
        int cantidad_registros_rechazados = 0;
        int mayor_val = 0;
        int menor_val = 0;
        int clasificacion_final = 0;
        int total_general = 0;
        int total_validos = 0;
        int total_rechazados = 0;
        int contador_registros_general = 0;
        int registros_especiales = 0;
        int mayor_general = 0;
        int menor_general = 0;
        int mayor_vendedor = 0;
        int menor_vendedor = 0;
        int codigo_mayor = 0;
        int codigo_menor = 0;
        int total_periodo1 = 0;
        int total_periodo2 = 0;


        double promedio = 0.0;
        double promedio_general = 0.0;
        double diferencia = 0.0;
        double porcentaje_validos = 0.0;
        double porcentaje_rechazados = 0.0;


        String clasificacion_texto = "";

        boolean hay_datos = false;

        // Arreglos inicializados
        int[][][] ventas = null;

        int[][] total_periodo = null;
        int[] total_vendedor = null;

        double[][] promedio_periodo = null;

        int[][] mayor_periodo = null;
        int[][] menor_periodo = null;
        int[][] rechazados_periodo = null;
        int[][] clasificacion_periodo = null;

        int[] clasificaciones = null;

        do {

            System.out.println();
            System.out.println("======================================");
            System.out.println("     SISTEMA DE CONTROL DE VENTAS");
            System.out.println("======================================");
            System.out.println("1. Ingresar nuevos vendedores");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.println("======================================");
            System.out.println("Seleccione una opcion: ");

            opc = sc.nextInt();

            while (opc < 1 || opc > 3) {

                System.out.println("ERROR: seleccione una opcion entre 1 y 3");
                opc = sc.nextInt();
            }

            switch (opc) {

                case 1:

                    System.out.println("Ingrese cuantos vendedores existen: ");
                    n_vendedores = sc.nextInt();

                    while (n_vendedores <= 0) {

                        System.out.println("ERROR: debe ingresar al menos un vendedor.");
                        System.out.println("Ingrese nuevamente la cantidad: ");
                        n_vendedores = sc.nextInt();
                    }

                    ventas = new int[n_vendedores + 1][3][6];

                    total_periodo = new int[n_vendedores + 1][3];
                    total_vendedor = new int[n_vendedores + 1];

                    promedio_periodo = new double[n_vendedores + 1][3];

                    mayor_periodo = new int[n_vendedores + 1][3];
                    menor_periodo = new int[n_vendedores + 1][3];
                    rechazados_periodo = new int[n_vendedores + 1][3];
                    clasificacion_periodo = new int[n_vendedores + 1][3];

                    clasificaciones = new int[6];

                    total_general = 0;
                    total_validos = 0;
                    total_rechazados = 0;
                    contador_registros_general = 0;
                    registros_especiales = 0;
                    mayor_general = 0;
                    menor_general = 0;
                    mayor_vendedor = 0;
                    menor_vendedor = 0;
                    codigo_mayor = 0;
                    codigo_menor = 0;

                    for (j = 1; j <= 5; j++) {
                        clasificaciones[j] = 0;
                    }

                    for (contador_vendedores = 1;
                         contador_vendedores <= n_vendedores;
                         contador_vendedores++) {

                        total_vendedor[contador_vendedores] = 0;

                        System.out.println();
                        System.out.println("========== VENDEDOR " + contador_vendedores + " ==========");

                        for (periodo = 1; periodo <= 2; periodo++) {

                            total_procesado = 0;
                            mayor_val = 0;
                            menor_val = 0;
                            cantidad_registros_validados = 0;
                            cantidad_registros_rechazados = 0;

                            System.out.println();
                            System.out.println("========== PERIODO " + periodo + " ==========");
                            System.out.println("Valores permitidos: 100 a 5000 dolares");

                            for (i = 1; i <= 5; i++) {

                                System.out.println("Ingrese la venta del registro " + i + ": ");
                                registro = sc.nextInt();

                                while (registro < 100 || registro > 5000) {

                                    System.out.println("ERROR: venta fuera del rango permitido.");
                                    System.out.println("Ingrese nuevamente el registro " + i + ": ");

                                    registro = sc.nextInt();

                                    cantidad_registros_rechazados = cantidad_registros_rechazados + 1;
                                }

                                ventas[contador_vendedores][periodo][i] = registro;

                                cantidad_registros_validados = cantidad_registros_validados + 1;

                                total_procesado = total_procesado + ventas[contador_vendedores][periodo][i];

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

                                if (registro > 4000) {
                                    registros_especiales = registros_especiales + 1;
                                }

                                contador_registros_general = contador_registros_general + 1;

                                if (contador_registros_general == 1) {

                                    mayor_general = registro;
                                    menor_general = registro;

                                } else {

                                    if (registro > mayor_general) {
                                        mayor_general = registro;
                                    }

                                    if (registro < menor_general) {
                                        menor_general = registro;
                                    }
                                }

                            }

                            total_validos = total_validos + cantidad_registros_validados;
                            total_rechazados = total_rechazados + cantidad_registros_rechazados;

                            promedio = (double) total_procesado / cantidad_registros_validados;

                            if (promedio >= 4000) {

                                clasificacion_final = 1;
                                clasificacion_texto = "Excelente";

                            } else if (promedio >= 3000) {

                                clasificacion_final = 2;
                                clasificacion_texto = "Muy bueno";

                            } else if (promedio >= 2000) {

                                clasificacion_final = 3;
                                clasificacion_texto = "Bueno";

                            } else if (promedio >= 1000) {

                                clasificacion_final = 4;
                                clasificacion_texto = "Regular";

                            } else {

                                clasificacion_final = 5;
                                clasificacion_texto = "Deficiente";
                            }

                            clasificaciones[clasificacion_final] = clasificaciones[clasificacion_final] + 1;

                            total_periodo[contador_vendedores][periodo] = total_procesado;

                            promedio_periodo[contador_vendedores][periodo] = promedio;

                            mayor_periodo[contador_vendedores][periodo] = mayor_val;

                            menor_periodo[contador_vendedores][periodo] = menor_val;

                            rechazados_periodo[contador_vendedores][periodo] =cantidad_registros_rechazados;

                            clasificacion_periodo[contador_vendedores][periodo] = clasificacion_final;

                            total_vendedor[contador_vendedores] = total_vendedor[contador_vendedores] + total_procesado;

                            total_general = total_general + total_procesado;

                            System.out.println();
                            System.out.println("------ INFORME PARCIAL ------");
                            System.out.println("VENDEDOR: " + contador_vendedores);
                            System.out.println("PERIODO: " + periodo);

                            for (i = 1; i <= 5; i++) {

                                System.out.println("REGISTRO " + i + ": $" + ventas[contador_vendedores][periodo][i]);
                            }

                            System.out.println("TOTAL PROCESADO: $" + total_procesado);
                            System.out.println("REGISTROS VALIDOS: " + cantidad_registros_validados);
                            System.out.println("REGISTROS RECHAZADOS: " + cantidad_registros_rechazados);
                            System.out.println("PROMEDIO: $" + promedio);
                            System.out.println("MAYOR VENTA: $" + mayor_val);
                            System.out.println("MENOR VENTA: $" + menor_val);
                            System.out.println("CLASIFICACION: " + clasificacion_texto);

                        }

                        total_periodo1 = total_periodo[contador_vendedores][1];
                        total_periodo2 = total_periodo[contador_vendedores][2];

                        diferencia = total_periodo2 - total_periodo1;

                        System.out.println();
                        System.out.println("------ COMPARACION DE PERIODOS ------");
                        System.out.println("VENDEDOR: " + contador_vendedores);
                        System.out.println("TOTAL PERIODO 1: $" + total_periodo1);
                        System.out.println("TOTAL PERIODO 2: $" + total_periodo2);
                        System.out.println("DIFERENCIA: $" + diferencia);

                        if (total_periodo2 > total_periodo1) {

                            System.out.println("RESULTADO: Las ventas aumentaron.");

                        } else if (total_periodo2 < total_periodo1) {

                            System.out.println("RESULTADO: Las ventas disminuyeron.");

                        } else {

                            System.out.println("RESULTADO: Las ventas se mantuvieron.");
                        }

                        if (contador_vendedores == 1) {

                            mayor_vendedor = total_vendedor[contador_vendedores];
                            menor_vendedor = total_vendedor[contador_vendedores];

                            codigo_mayor = contador_vendedores;
                            codigo_menor = contador_vendedores;

                        } else {

                            if (total_vendedor[contador_vendedores] > mayor_vendedor) {

                                mayor_vendedor = total_vendedor[contador_vendedores];
                                codigo_mayor = contador_vendedores;
                            }

                            if (total_vendedor[contador_vendedores] < menor_vendedor) {

                                menor_vendedor = total_vendedor[contador_vendedores];
                                codigo_menor = contador_vendedores;
                            }
                        }

                        System.out.println("TOTAL DEL VENDEDOR: $" + total_vendedor[contador_vendedores]);

                    }

                    promedio_general = (double) total_general / total_validos;

                    porcentaje_validos = (total_validos * 100.0) / (total_validos + total_rechazados);

                    if ((total_validos + total_rechazados) > 0) {

                        porcentaje_rechazados = (total_rechazados * 100.0) / (total_validos + total_rechazados);

                    } else {

                        porcentaje_rechazados = 0;
                    }

                    hay_datos = true;

                    System.out.println();
                    System.out.println("======================================");
                    System.out.println("       PROCESAMIENTO FINALIZADO");
                    System.out.println("======================================");
                    System.out.println("Seleccione la opcion 2 para consultar el informe general.");

                    break;

                case 2:

                    if (hay_datos == false) {

                        System.out.println("ERROR: primero debe ingresar vendedores.");

                    } else {

                        System.out.println();
                        System.out.println("======================================");
                        System.out.println("         INFORME GENERAL");
                        System.out.println("======================================");

                        for (contador_vendedores = 1; contador_vendedores <= n_vendedores; contador_vendedores++) {

                            System.out.println();
                            System.out.println("------ VENDEDOR " + contador_vendedores + " ------");

                            for (periodo = 1; periodo <= 2; periodo++) {

                                System.out.println("PERIODO: " + periodo);

                                for (i = 1; i <= 5; i++) {

                                    System.out.println("REGISTRO " + i + ": $" + ventas[contador_vendedores][periodo][i]);
                                }

                                System.out.println("TOTAL: $" + total_periodo[contador_vendedores][periodo]);

                                System.out.println("PROMEDIO: $" + promedio_periodo[contador_vendedores][periodo]);

                                System.out.println("MAYOR VENTA: $" + mayor_periodo[contador_vendedores][periodo]);

                                System.out.println("MENOR VENTA: $" + menor_periodo[contador_vendedores][periodo]);

                                System.out.println("RECHAZADOS: " + rechazados_periodo[contador_vendedores][periodo]);

                                switch (clasificacion_periodo[contador_vendedores][periodo]) {

                                    case 1:
                                        clasificacion_texto = "Excelente";
                                        break;

                                    case 2:
                                        clasificacion_texto = "Muy bueno";
                                        break;

                                    case 3:
                                        clasificacion_texto = "Bueno";
                                        break;

                                    case 4:
                                        clasificacion_texto = "Regular";
                                        break;

                                    case 5:
                                        clasificacion_texto = "Deficiente";
                                        break;
                                }

                                System.out.println("CLASIFICACION: " + clasificacion_texto);

                            }

                            System.out.println("TOTAL DEL VENDEDOR: $" + total_vendedor[contador_vendedores]);

                            diferencia = total_periodo[contador_vendedores][2] - total_periodo[contador_vendedores][1];

                            System.out.println("DIFERENCIA ENTRE PERIODOS: $" + diferencia);

                            if (diferencia > 0) {

                                System.out.println("COMPARACION: Aumento de ventas");

                            } else if (diferencia < 0) {

                                System.out.println("COMPARACION: Disminucion de ventas");

                            } else {

                                System.out.println("COMPARACION: Ventas iguales");
                            }

                        }

                        System.out.println();
                        System.out.println("======================================");
                        System.out.println("        ESTADISTICAS GENERALES");
                        System.out.println("======================================");

                        System.out.println("CANTIDAD DE VENDEDORES: " + n_vendedores);
                        System.out.println("TOTAL GENERAL VENDIDO: $" + total_general);
                        System.out.println("PROMEDIO GENERAL: $" + promedio_general);
                        System.out.println("TOTAL DE REGISTROS VALIDOS: " + total_validos);
                        System.out.println("TOTAL DE REGISTROS RECHAZADOS: " + total_rechazados);
                        System.out.println("PORCENTAJE DE REGISTROS VALIDOS: " + porcentaje_validos + "%");
                        System.out.println("PORCENTAJE DE REGISTROS RECHAZADOS: " + porcentaje_rechazados + "%");
                        System.out.println("MAYOR VENTA GENERAL: $" + mayor_general);
                        System.out.println("MENOR VENTA GENERAL: $" + menor_general);
                        System.out.println("REGISTROS SUPERIORES A $4000: " + registros_especiales);

                        System.out.println();
                        System.out.println("------ CLASIFICACIONES ------");
                        System.out.println("EXCELENTE: " + clasificaciones[1]);
                        System.out.println("MUY BUENO: " + clasificaciones[2]);
                        System.out.println("BUENO: " + clasificaciones[3]);
                        System.out.println("REGULAR: " + clasificaciones[4]);
                        System.out.println("DEFICIENTE: " + clasificaciones[5]);

                        System.out.println();
                        System.out.println("------ COMPARACION ENTRE VENDEDORES ------");
                        System.out.println("VENDEDOR CON MAYORES VENTAS: " + codigo_mayor);
                        System.out.println("TOTAL VENDIDO: $" + mayor_vendedor);
                        System.out.println("VENDEDOR CON MENORES VENTAS: " + codigo_menor);
                        System.out.println("TOTAL VENDIDO: $" + menor_vendedor);

                    }

                    break;

                case 3:

                    System.out.println("Gracias por utilizar el sistema de ventas.");
                    System.out.println("Programa finalizado correctamente.");

                    break;

            }

        } while (opc != 3);

        sc.close();
    }
}
