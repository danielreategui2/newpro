
import java.util.Scanner;

public class Ej753_administracion_inventario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_productos = 0;
        int i = 0;
        int periodo = 0;
        int registro = 0;
        int opcion_ = 1;
        int contador = 0;
        double stock[][][] = new double[101][3][6];
        double total_periodo[][] = new double[101][3];
        double promedio_periodo[][] = new double[101][3];
        double mayor[][] = new double[101][3];
        double menor[][] = new double[101][3];
        int rechazados[][] = new int[101][3];
        int especiales[][] = new int[101][3];
        double total_general = 0.0;
        double promedio_general = 0.0;
        double mayor_general = 0.0;
        double menor_general = 0.0;
        int registros_validos = 0;
        int registros_rechazados = 0;
        int contador_especiales = 0;
        int alto = 0;
        int suficiente = 0;
        int moderado = 0;
        int bajo = 0;
        int critico = 0;
        int total_periodos = 0;
        String clasificacion[][] = new String[101][3];

        while (opcion_ != 3) {
            System.out.println("\n===== SISTEMA DE ADMINISTRACION DE INVENTARIO =====");
            System.out.println("1. Ingresar nuevo producto");
            System.out.println("2. Consultar reportes");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion:");
            opcion_ = sc.nextInt();

            switch (opcion_) {
                case 1:
                    if (n_productos < 100) {
                        n_productos++;

                        System.out.println("\n===== PRODUCTO " + n_productos + " =====");

                        for (periodo = 1; periodo <= 2; periodo++) {
                            total_periodo[n_productos][periodo] = 0;
                            rechazados[n_productos][periodo] = 0;
                            especiales[n_productos][periodo] = 0;

                            System.out.println("\nPERIODO " + periodo);

                            for (registro = 1; registro <= 5; registro++) {
                                System.out.println("Ingrese la cantidad de unidades del registro " + registro + ":");
                                stock[n_productos][periodo][registro] = sc.nextDouble();

                                while (stock[n_productos][periodo][registro] < 0 || stock[n_productos][periodo][registro] > 1000) {
                                    rechazados[n_productos][periodo]++;
                                    registros_rechazados++;

                                    System.out.println("Valor incorrecto. Ingrese una cantidad entre 0 y 1000:");
                                    stock[n_productos][periodo][registro] = sc.nextDouble();
                                }

                                total_periodo[n_productos][periodo] += stock[n_productos][periodo][registro];
                                registros_validos++;

                                if (stock[n_productos][periodo][registro] == 1000) {
                                    especiales[n_productos][periodo]++;
                                    contador_especiales++;
                                }

                                if (registro == 1) {
                                    mayor[n_productos][periodo] = stock[n_productos][periodo][registro];
                                    menor[n_productos][periodo] = stock[n_productos][periodo][registro];
                                } else {
                                    if (stock[n_productos][periodo][registro] > mayor[n_productos][periodo]) {
                                        mayor[n_productos][periodo] = stock[n_productos][periodo][registro];
                                    }

                                    if (stock[n_productos][periodo][registro] < menor[n_productos][periodo]) {
                                        menor[n_productos][periodo] = stock[n_productos][periodo][registro];
                                    }
                                }
                            }

                            promedio_periodo[n_productos][periodo] = total_periodo[n_productos][periodo] / 5;

                            if (promedio_periodo[n_productos][periodo] >= 800) {
                                clasificacion[n_productos][periodo] = "Stock alto";
                                alto++;
                            } else if (promedio_periodo[n_productos][periodo] >= 600) {
                                clasificacion[n_productos][periodo] = "Stock suficiente";
                                suficiente++;
                            } else if (promedio_periodo[n_productos][periodo] >= 400) {
                                clasificacion[n_productos][periodo] = "Stock moderado";
                                moderado++;
                            } else if (promedio_periodo[n_productos][periodo] >= 200) {
                                clasificacion[n_productos][periodo] = "Stock bajo";
                                bajo++;
                            } else {
                                clasificacion[n_productos][periodo] = "Stock critico";
                                critico++;
                            }

                            System.out.println("\n----- RESUMEN DEL PERIODO " + periodo + " -----");
                            System.out.println("Total de unidades: " + total_periodo[n_productos][periodo]);
                            System.out.println("Promedio: " + promedio_periodo[n_productos][periodo]);
                            System.out.println("Mayor cantidad: " + mayor[n_productos][periodo]);
                            System.out.println("Menor cantidad: " + menor[n_productos][periodo]);
                            System.out.println("Registros rechazados: " + rechazados[n_productos][periodo]);
                            System.out.println("Registros especiales: " + especiales[n_productos][periodo]);
                            System.out.println("Clasificacion: " + clasificacion[n_productos][periodo]);
                        }

                        System.out.println("\n===== COMPARACION DE PERIODOS =====");

                        if (total_periodo[n_productos][1] > total_periodo[n_productos][2]) {
                            System.out.println("El periodo 1 tuvo mayor cantidad de inventario.");
                        } else if (total_periodo[n_productos][1] < total_periodo[n_productos][2]) {
                            System.out.println("El periodo 2 tuvo mayor cantidad de inventario.");
                        } else {
                            System.out.println("Los dos periodos tuvieron la misma cantidad de inventario.");
                        }
                    } else {
                        System.out.println("Se alcanzo el limite maximo de productos.");
                    }
                    break;

                case 2:
                    if (n_productos > 0) {
                        System.out.println("\n========== REPORTE GENERAL ==========");

                        total_general = 0;
                        mayor_general = 0;
                        menor_general = 1000;
                        contador = 0;

                        for (i = 1; i <= n_productos; i++) {
                            System.out.println("\n===== PRODUCTO " + i + " =====");

                            for (periodo = 1; periodo <= 2; periodo++) {
                                System.out.println("Periodo: " + periodo);
                                System.out.println("Total: " + total_periodo[i][periodo]);
                                System.out.println("Promedio: " + promedio_periodo[i][periodo]);
                                System.out.println("Mayor: " + mayor[i][periodo]);
                                System.out.println("Menor: " + menor[i][periodo]);
                                System.out.println("Rechazados: " + rechazados[i][periodo]);
                                System.out.println("Especiales: " + especiales[i][periodo]);
                                System.out.println("Clasificacion: " + clasificacion[i][periodo]);

                                total_general += total_periodo[i][periodo];

                                if (mayor[i][periodo] > mayor_general) {
                                    mayor_general = mayor[i][periodo];
                                }

                                if (menor[i][periodo] < menor_general) {
                                    menor_general = menor[i][periodo];
                                }

                                contador += 5;
                            }

                            System.out.println("Comparacion del producto " + i + ":");

                            if (total_periodo[i][1] > total_periodo[i][2]) {
                                System.out.println("El periodo 1 tuvo mayor inventario.");
                            } else if (total_periodo[i][1] < total_periodo[i][2]) {
                                System.out.println("El periodo 2 tuvo mayor inventario.");
                            } else {
                                System.out.println("Ambos periodos tuvieron el mismo inventario.");
                            }
                        }

                        promedio_general = total_general / contador;

                        System.out.println("\n===== ESTADISTICAS GENERALES =====");
                        System.out.println("Productos procesados: " + n_productos);
                        System.out.println("Registros validos: " + registros_validos);
                        System.out.println("Registros rechazados: " + registros_rechazados);
                        System.out.println("Registros especiales: " + contador_especiales);
                        System.out.println("Total general de unidades: " + total_general);
                        System.out.println("Promedio general: " + promedio_general);
                        System.out.println("Mayor cantidad registrada: " + mayor_general);
                        System.out.println("Menor cantidad registrada: " + menor_general);

                        total_periodos = n_productos * 2;

                        System.out.println("\n===== CLASIFICACION GENERAL =====");
                        System.out.println("Stock alto: " + alto + " (" + (double) alto / total_periodos * 100 + "%)");
                        System.out.println("Stock suficiente: " + suficiente + " (" + (double) suficiente / total_periodos * 100 + "%)");
                        System.out.println("Stock moderado: " + moderado + " (" + (double) moderado / total_periodos * 100 + "%)");
                        System.out.println("Stock bajo: " + bajo + " (" + (double) bajo / total_periodos * 100 + "%)");
                        System.out.println("Stock critico: " + critico + " (" + (double) critico / total_periodos * 100 + "%)");
                    } else {
                        System.out.println("No existen productos registrados.");
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion incorrecta. Seleccione una opcion del menu.");
                    break;
            }
        }

        System.out.println("Sistema finalizado.");
        sc.close();
    }
}
