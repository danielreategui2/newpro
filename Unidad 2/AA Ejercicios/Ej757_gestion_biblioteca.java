
import java.util.Scanner;

public class Ej757_gestion_biblioteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0, total_lect = 0, i = 0, j = 0, p = 0, r = 0;
        int total_proc = 0, validados = 0, rechazados = 0;
        int mayor = 0, menor = 0, especiales = 0;
        int rechazados_lect = 0, especiales_lect = 0;

        int total_gen = 0, val_gen = 0, rech_gen = 0, esp_gen = 0;
        int max_gen = 0, min_gen = 0;
        int mayor_tot = 0, menor_tot = 0, lect_mayor = 0, lect_menor = 0;

        int c_muy_alto = 0, c_alto = 0, c_moderado = 0;
        int c_bajo = 0, c_muy_bajo = 0;

        int total_1 = 0, total_2 = 0;
        float prom = 0.0f, prom_1 = 0.0f, prom_2 = 0.0f, prom_final = 0.0f;
        float prom_gen = 0.0f, porc_esp = 0.0f, porc_rech = 0.0f;
        float mayor_prom = 0.0f, menor_prom = 0.0f;
        int lect_prom_mayor = 0, lect_prom_menor = 0;

        String clasif = "", comp = "", entrada = "";
        int op_ = 1;

        int[][][] reg_arr = new int[1001][3][6];
        int[][] total_per = new int[1001][3];
        int[][] mayor_per = new int[1001][3];
        int[][] menor_per = new int[1001][3];
        int[][] rech_per = new int[1001][3];
        int[][] esp_per = new int[1001][3];
        float[][] prom_per = new float[1001][3];
        String[][] clasif_per = new String[1001][3];

        int[] total_arr = new int[1001];
        int[] rech_arr = new int[1001];
        int[] esp_arr = new int[1001];
        int[] mayor_arr = new int[1001];
        int[] menor_arr = new int[1001];
        float[] prom_arr = new float[1001];
        String[] clasif_arr = new String[1001];
        String[] comp_arr = new String[1001];

        do {
            System.out.println();
            System.out.println("========== SISTEMA DE GESTION BIBLIOTECARIA ==========");
            System.out.println("1. Ingresar nuevos lectores");
            System.out.println("2. Consultar informes y estadisticas");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion: ");

            op_ = Integer.parseInt(sc.nextLine());

            while (op_ < 1 || op_ > 3) {
                System.out.println("ERROR: Seleccione una opcion entre 1 y 3.");
                op_ = Integer.parseInt(sc.nextLine());
            }

            switch (op_) {
                case 1:
                    if (total_lect == 0) {
                        System.out.println("Ingrese la cantidad de lectores: ");
                    } else {
                        System.out.println("Ingrese cuantos lectores adicionales desea ingresar: ");
                    }

                    entrada = sc.nextLine();

                    while (entrada.isEmpty()) {
                        System.out.println("ERROR: Ingrese una cantidad.");
                        entrada = sc.nextLine();
                    }

                    n_nuevos = Integer.parseInt(entrada);

                    while (n_nuevos <= 0 || total_lect + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("El limite es de 1000 lectores.");
                        entrada = sc.nextLine();
                        n_nuevos = Integer.parseInt(entrada);
                    }

                    for (j = 1; j <= n_nuevos; j++) {
                        total_lect++;

                        total_1 = 0;
                        total_2 = 0;
                        rechazados_lect = 0;
                        especiales_lect = 0;

                        System.out.println();
                        System.out.println("========== LECTOR " + total_lect + " ==========");

                        for (p = 1; p <= 2; p++) {
                            total_proc = 0;
                            mayor = 0;
                            menor = 0;
                            validados = 0;
                            rechazados = 0;
                            especiales = 0;

                            System.out.println();
                            System.out.println("========== PERIODO " + p + " ==========");
                            System.out.println("Ingrese los 5 registros de libros prestados.");
                            System.out.println("Rango permitido: 0 a 30 libros.");

                            for (i = 1; i <= 5; i++) {
                                do {
                                    System.out.println("Ingrese los libros del registro " + i + ": ");
                                    entrada = sc.nextLine();
                                } while (entrada.isEmpty());

                                r = Integer.parseInt(entrada);

                                while (r < 0 || r > 30) {
                                    System.out.println("ERROR: Valor fuera del rango.");
                                    rechazados++;

                                    do {
                                        System.out.println("Ingrese nuevamente el registro " + i + ": ");
                                        entrada = sc.nextLine();
                                    } while (entrada.isEmpty());

                                    r = Integer.parseInt(entrada);
                                }

                                validados++;
                                reg_arr[total_lect][p][i] = r;

                                if (i == 1) {
                                    mayor = r;
                                    menor = r;
                                } else {
                                    if (r > mayor) {
                                        mayor = r;
                                    }

                                    if (r < menor) {
                                        menor = r;
                                    }
                                }

                                total_proc += r;

                                if (r == 30) {
                                    especiales++;
                                }

                                if (total_gen + val_gen == 0) {
                                    max_gen = r;
                                    min_gen = r;
                                } else {
                                    if (r > max_gen) {
                                        max_gen = r;
                                    }

                                    if (r < min_gen) {
                                        min_gen = r;
                                    }
                                }

                                val_gen++;
                            }

                            prom = total_proc / (float) validados;

                            if (prom >= 25) {
                                clasif = "Prestamo muy alto";
                            } else if (prom >= 20) {
                                clasif = "Prestamo alto";
                            } else if (prom >= 15) {
                                clasif = "Prestamo moderado";
                            } else if (prom >= 10) {
                                clasif = "Prestamo bajo";
                            } else {
                                clasif = "Prestamo muy bajo";
                            }

                            total_per[total_lect][p] = total_proc;
                            mayor_per[total_lect][p] = mayor;
                            menor_per[total_lect][p] = menor;
                            rech_per[total_lect][p] = rechazados;
                            esp_per[total_lect][p] = especiales;
                            prom_per[total_lect][p] = prom;
                            clasif_per[total_lect][p] = clasif;

                            if (p == 1) {
                                total_1 = total_proc;
                                prom_1 = prom;
                            } else {
                                total_2 = total_proc;
                                prom_2 = prom;
                            }

                            rechazados_lect += rechazados;
                            especiales_lect += especiales;

                            rech_gen += rechazados;
                            esp_gen += especiales;
                            total_gen += total_proc;

                            System.out.println();
                            System.out.println("-------- INFORME PARCIAL --------");
                            System.out.println("LECTOR: " + total_lect);
                            System.out.println("PERIODO: " + p);

                            for (i = 1; i <= 5; i++) {
                                System.out.println("REGISTRO " + i + ": " + reg_arr[total_lect][p][i] + " libros");
                            }

                            System.out.println("TOTAL PROCESADO: " + total_proc);
                            System.out.println("REGISTROS VALIDOS: " + validados);
                            System.out.println("REGISTROS RECHAZADOS: " + rechazados);
                            System.out.println("REGISTROS ESPECIALES: " + especiales);
                            System.out.println("PROMEDIO: " + prom);
                            System.out.println("MAYOR VALOR: " + mayor);
                            System.out.println("MENOR VALOR: " + menor);
                            System.out.println("CLASIFICACION: " + clasif);
                        }

                        prom_final = (prom_1 + prom_2) / 2.0f;

                        if (prom_2 > prom_1) {
                            comp = "Aumento de prestamos";
                        } else if (prom_2 < prom_1) {
                            comp = "Disminucion de prestamos";
                        } else {
                            comp = "Prestamos iguales";
                        }

                        if (prom_final >= 25) {
                            clasif = "Prestamo muy alto";
                            c_muy_alto++;
                        } else if (prom_final >= 20) {
                            clasif = "Prestamo alto";
                            c_alto++;
                        } else if (prom_final >= 15) {
                            clasif = "Prestamo moderado";
                            c_moderado++;
                        } else if (prom_final >= 10) {
                            clasif = "Prestamo bajo";
                            c_bajo++;
                        } else {
                            clasif = "Prestamo muy bajo";
                            c_muy_bajo++;
                        }

                        total_arr[total_lect] = total_1 + total_2;
                        rech_arr[total_lect] = rechazados_lect;
                        esp_arr[total_lect] = especiales_lect;
                        prom_arr[total_lect] = prom_final;
                        clasif_arr[total_lect] = clasif;
                        comp_arr[total_lect] = comp;

                        mayor_arr[total_lect] = mayor_per[total_lect][1];
                        menor_arr[total_lect] = menor_per[total_lect][1];

                        if (mayor_per[total_lect][2] > mayor_arr[total_lect]) {
                            mayor_arr[total_lect] = mayor_per[total_lect][2];
                        }

                        if (menor_per[total_lect][2] < menor_arr[total_lect]) {
                            menor_arr[total_lect] = menor_per[total_lect][2];
                        }

                        if (total_lect == 1) {
                            mayor_tot = total_arr[total_lect];
                            menor_tot = total_arr[total_lect];
                            lect_mayor = total_lect;
                            lect_menor = total_lect;
                        } else {
                            if (total_arr[total_lect] > mayor_tot) {
                                mayor_tot = total_arr[total_lect];
                                lect_mayor = total_lect;
                            }

                            if (total_arr[total_lect] < menor_tot) {
                                menor_tot = total_arr[total_lect];
                                lect_menor = total_lect;
                            }
                        }

                        System.out.println();
                        System.out.println("========== RESUMEN DEL LECTOR " + total_lect + " ==========");
                        System.out.println("TOTAL DE LIBROS: " + total_arr[total_lect]);
                        System.out.println("PROMEDIO PERIODO 1: " + prom_1);
                        System.out.println("PROMEDIO PERIODO 2: " + prom_2);
                        System.out.println("PROMEDIO GENERAL: " + prom_final);
                        System.out.println("REGISTROS RECHAZADOS: " + rechazados_lect);
                        System.out.println("REGISTROS ESPECIALES: " + especiales_lect);
                        System.out.println("MAYOR VALOR: " + mayor_arr[total_lect]);
                        System.out.println("MENOR VALOR: " + menor_arr[total_lect]);
                        System.out.println("CLASIFICACION: " + clasif);
                        System.out.println("COMPARACION: " + comp);
                    }
                    break;

                case 2:
                    if (total_lect == 0) {
                        System.out.println("No existen lectores registrados.");
                    } else {
                        System.out.println();
                        System.out.println("========== INFORME GENERAL ==========");

                        for (j = 1; j <= total_lect; j++) {
                            System.out.println();
                            System.out.println("========== LECTOR " + j + " ==========");

                            for (p = 1; p <= 2; p++) {
                                System.out.println();
                                System.out.println("PERIODO: " + p);

                                for (i = 1; i <= 5; i++) {
                                    System.out.println("REGISTRO " + i + ": " + reg_arr[j][p][i]);
                                }

                                System.out.println("TOTAL: " + total_per[j][p]);
                                System.out.println("PROMEDIO: " + prom_per[j][p]);
                                System.out.println("MAYOR: " + mayor_per[j][p]);
                                System.out.println("MENOR: " + menor_per[j][p]);
                                System.out.println("RECHAZADOS: " + rech_per[j][p]);
                                System.out.println("ESPECIALES: " + esp_per[j][p]);
                                System.out.println("CLASIFICACION: " + clasif_per[j][p]);
                            }

                            System.out.println("TOTAL GENERAL: " + total_arr[j]);
                            System.out.println("PROMEDIO FINAL: " + prom_arr[j]);
                            System.out.println("MAYOR REGISTRO: " + mayor_arr[j]);
                            System.out.println("MENOR REGISTRO: " + menor_arr[j]);
                            System.out.println("RECHAZADOS: " + rech_arr[j]);
                            System.out.println("ESPECIALES: " + esp_arr[j]);
                            System.out.println("CLASIFICACION: " + clasif_arr[j]);
                            System.out.println("COMPARACION: " + comp_arr[j]);
                        }

                        mayor_prom = prom_arr[1];
                        menor_prom = prom_arr[1];
                        lect_prom_mayor = 1;
                        lect_prom_menor = 1;

                        for (i = 2; i <= total_lect; i++) {
                            if (prom_arr[i] > mayor_prom) {
                                mayor_prom = prom_arr[i];
                                lect_prom_mayor = i;
                            }

                            if (prom_arr[i] < menor_prom) {
                                menor_prom = prom_arr[i];
                                lect_prom_menor = i;
                            }
                        }

                        prom_gen = total_gen / (float) val_gen;
                        porc_esp = (esp_gen / (float) val_gen) * 100.0f;

                        if (val_gen + rech_gen > 0) {
                            porc_rech = (rech_gen / (float) (val_gen + rech_gen)) * 100.0f;
                        } else {
                            porc_rech = 0.0f;
                        }

                        System.out.println();
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE LECTORES: " + total_lect);
                        System.out.println("TOTAL GENERAL DE LIBROS: " + total_gen);
                        System.out.println("TOTAL DE REGISTROS VALIDOS: " + val_gen);
                        System.out.println("TOTAL DE REGISTROS RECHAZADOS: " + rech_gen);
                        System.out.println("TOTAL DE REGISTROS ESPECIALES: " + esp_gen);
                        System.out.println("PROMEDIO GENERAL: " + prom_gen);

                        System.out.println();
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR REGISTRO: " + max_gen);
                        System.out.println("MENOR REGISTRO: " + min_gen);

                        System.out.println();
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE REGISTROS ESPECIALES: " + porc_esp + "%");
                        System.out.println("PORCENTAJE DE REGISTROS RECHAZADOS: " + porc_rech + "%");

                        System.out.println();
                        System.out.println("========== CLASIFICACIONES ==========");
                        System.out.println("PRESTAMO MUY ALTO: " + c_muy_alto);
                        System.out.println("PRESTAMO ALTO: " + c_alto);
                        System.out.println("PRESTAMO MODERADO: " + c_moderado);
                        System.out.println("PRESTAMO BAJO: " + c_bajo);
                        System.out.println("PRESTAMO MUY BAJO: " + c_muy_bajo);

                        System.out.println();
                        System.out.println("========== COMPARACION DE LECTORES ==========");
                        System.out.println("MAYOR TOTAL: LECTOR " + lect_mayor);
                        System.out.println("TOTAL: " + mayor_tot);
                        System.out.println("MENOR TOTAL: LECTOR " + lect_menor);
                        System.out.println("TOTAL: " + menor_tot);

                        System.out.println();
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: LECTOR " + lect_prom_mayor);
                        System.out.println("PROMEDIO: " + mayor_prom);
                        System.out.println("MENOR PROMEDIO: LECTOR " + lect_prom_menor);
                        System.out.println("PROMEDIO: " + menor_prom);
                    }
                    break;

                case 3:
                    System.out.println("Operacion finalizada.");
                    break;
            }
        } while (op_ != 3);

        System.out.println("Sistema finalizado correctamente.");
        sc.close();
    }
}
