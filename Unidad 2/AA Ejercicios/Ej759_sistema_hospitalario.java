
import java.util.Scanner;

public class Ej759_sistema_hospitalario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0, total_pac = 0, i = 0, j = 0, p = 0;
        int reg = 0, total_reg = 0, val = 0, rech = 0;
        int mayor = 0, menor = 0, esp = 0;
        int rech_pac = 0, esp_pac = 0;
        int val_gen = 0, rech_gen = 0, esp_gen = 0, total_gen = 0;
        int cont_crit = 0, cont_alta = 0, cont_mod = 0, cont_baja = 0, cont_muy_baja = 0;
        int pac_may = 0, pac_men = 0, reg_may = 0, reg_men = 0;
        int cod_may = 0, cod_men = 0;
        int total_p1 = 0, total_p2 = 0, total_pac_ = 0;
        float prom = 0.0f, prom_p1 = 0.0f, prom_p2 = 0.0f;
        float prom_final = 0.0f, prom_gen = 0.0f;
        float prom_may = 0.0f, prom_men = 0.0f;
        float porc_rech = 0.0f, porc_esp = 0.0f;
        int mayor_gen = 0, menor_gen = 0;
        String opc = "1", entrada = "";
        String clasif = "", clasif_p1 = "", clasif_p2 = "", comp = "";
        int[] total_arr = new int[1001];
        int[] rech_arr = new int[1001];
        int[] esp_arr = new int[1001];
        int[] mayor_arr = new int[1001];
        int[] menor_arr = new int[1001];
        int[] total_p1_arr = new int[1001];
        int[] total_p2_arr = new int[1001];
        int[] mayor_p1_arr = new int[1001];
        int[] menor_p1_arr = new int[1001];
        int[] mayor_p2_arr = new int[1001];
        int[] menor_p2_arr = new int[1001];
        float[] prom_p1_arr = new float[1001];
        float[] prom_p2_arr = new float[1001];
        float[] prom_arr = new float[1001];
        String[] clasif_p1_arr = new String[1001];
        String[] clasif_p2_arr = new String[1001];
        String[] clasif_arr = new String[1001];
        String[] comp_arr = new String[1001];
        int[][] total_per = new int[1001][3];
        int[][] mayor_per = new int[1001][3];
        int[][] menor_per = new int[1001][3];
        int[][] rech_per = new int[1001][3];
        int[][] esp_per = new int[1001][3];
        float[][] prom_per = new float[1001][3];
        String[][] clasif_per = new String[1001][3];

        do {
            switch (opc) {
                case "1":
                    if (total_pac == 0) {
                        System.out.println("Ingrese cuantos pacientes existen: ");
                    } else {
                        System.out.println("Ingrese cuantos pacientes adicionales desea ingresar: ");
                    }

                    do {
                        entrada = sc.nextLine();
                    } while (entrada.isEmpty());

                    n_nuevos = Integer.parseInt(entrada);

                    while (n_nuevos <= 0 || total_pac + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 pacientes.");
                        entrada = sc.nextLine();
                        n_nuevos = Integer.parseInt(entrada);
                    }

                    for (j = 1; j <= n_nuevos; j++) {
                        total_pac++;
                        total_p1 = 0;
                        total_p2 = 0;
                        rech_pac = 0;
                        esp_pac = 0;

                        System.out.println();
                        System.out.println("========== PACIENTE " + total_pac + " ==========");

                        for (p = 1; p <= 2; p++) {
                            total_reg = 0;
                            mayor = 0;
                            menor = 0;
                            val = 0;
                            rech = 0;
                            esp = 0;

                            System.out.println();
                            System.out.println("========== PERIODO " + p + " ==========");
                            System.out.println("Ingrese los 5 niveles de prioridad.");
                            System.out.println("Rango permitido: 1 a 100 puntos.");

                            for (i = 1; i <= 5; i++) {
                                do {
                                    System.out.println("Ingrese la prioridad del registro " + i + ": ");
                                    entrada = sc.nextLine();
                                } while (entrada.isEmpty());

                                reg = Integer.parseInt(entrada);

                                while (reg < 1 || reg > 100) {
                                    System.out.println("ERROR: Valor fuera del rango.");
                                    rech++;

                                    do {
                                        System.out.println("Ingrese nuevamente el registro " + i + ": ");
                                        entrada = sc.nextLine();
                                    } while (entrada.isEmpty());

                                    reg = Integer.parseInt(entrada);
                                }

                                val++;

                                if (i == 1) {
                                    mayor = reg;
                                    menor = reg;
                                } else {
                                    if (reg > mayor) {
                                        mayor = reg;
                                    }
                                    if (reg < menor) {
                                        menor = reg;
                                    }
                                }

                                total_reg += reg;

                                if (reg == 100) {
                                    esp++;
                                }

                                if (total_pac == 1 && p == 1 && i == 1) {
                                    mayor_gen = reg;
                                    menor_gen = reg;
                                } else {
                                    if (reg > mayor_gen) {
                                        mayor_gen = reg;
                                    }
                                    if (reg < menor_gen) {
                                        menor_gen = reg;
                                    }
                                }
                            }

                            prom = (float) total_reg / val;

                            if (prom >= 80) {
                                clasif = "Prioridad critica";
                            } else if (prom >= 60) {
                                clasif = "Prioridad alta";
                            } else if (prom >= 40) {
                                clasif = "Prioridad moderada";
                            } else if (prom >= 20) {
                                clasif = "Prioridad baja";
                            } else {
                                clasif = "Prioridad muy baja";
                            }

                            total_per[total_pac][p] = total_reg;
                            mayor_per[total_pac][p] = mayor;
                            menor_per[total_pac][p] = menor;
                            rech_per[total_pac][p] = rech;
                            esp_per[total_pac][p] = esp;
                            prom_per[total_pac][p] = prom;
                            clasif_per[total_pac][p] = clasif;

                            if (p == 1) {
                                total_p1 = total_reg;
                                prom_p1 = prom;
                                clasif_p1 = clasif;
                                mayor_p1_arr[total_pac] = mayor;
                                menor_p1_arr[total_pac] = menor;
                            } else {
                                total_p2 = total_reg;
                                prom_p2 = prom;
                                clasif_p2 = clasif;
                                mayor_p2_arr[total_pac] = mayor;
                                menor_p2_arr[total_pac] = menor;
                            }

                            rech_pac += rech;
                            esp_pac += esp;
                            val_gen += val;
                            rech_gen += rech;
                            esp_gen += esp;
                            total_gen += total_reg;

                            System.out.println();
                            System.out.println("-------- INFORME PARCIAL --------");
                            System.out.println("PACIENTE: " + total_pac);
                            System.out.println("PERIODO: " + p);
                            System.out.println("TOTAL PROCESADO: " + total_reg);
                            System.out.println("REGISTROS VALIDOS: " + val);
                            System.out.println("REGISTROS RECHAZADOS: " + rech);
                            System.out.println("REGISTROS ESPECIALES: " + esp);
                            System.out.println("PROMEDIO: " + prom);
                            System.out.println("MAYOR VALOR: " + mayor);
                            System.out.println("MENOR VALOR: " + menor);
                            System.out.println("CLASIFICACION: " + clasif);
                        }

                        prom_final = (prom_p1 + prom_p2) / 2.0f;

                        if (prom_p2 > prom_p1) {
                            comp = "Aumento de prioridad";
                        } else if (prom_p2 < prom_p1) {
                            comp = "Disminucion de prioridad";
                        } else {
                            comp = "Se mantuvo la prioridad";
                        }

                        if (prom_final >= 80) {
                            clasif = "Prioridad critica";
                            cont_crit++;
                        } else if (prom_final >= 60) {
                            clasif = "Prioridad alta";
                            cont_alta++;
                        } else if (prom_final >= 40) {
                            clasif = "Prioridad moderada";
                            cont_mod++;
                        } else if (prom_final >= 20) {
                            clasif = "Prioridad baja";
                            cont_baja++;
                        } else {
                            clasif = "Prioridad muy baja";
                            cont_muy_baja++;
                        }

                        total_pac_ = total_p1 + total_p2;
                        total_arr[total_pac] = total_pac_;
                        total_p1_arr[total_pac] = total_p1;
                        total_p2_arr[total_pac] = total_p2;
                        rech_arr[total_pac] = rech_pac;
                        esp_arr[total_pac] = esp_pac;
                        mayor_arr[total_pac] = mayor_p1_arr[total_pac];
                        menor_arr[total_pac] = menor_p1_arr[total_pac];

                        if (mayor_p2_arr[total_pac] > mayor_arr[total_pac]) {
                            mayor_arr[total_pac] = mayor_p2_arr[total_pac];
                        }
                        if (menor_p2_arr[total_pac] < menor_arr[total_pac]) {
                            menor_arr[total_pac] = menor_p2_arr[total_pac];
                        }

                        prom_p1_arr[total_pac] = prom_p1;
                        prom_p2_arr[total_pac] = prom_p2;
                        prom_arr[total_pac] = prom_final;
                        clasif_p1_arr[total_pac] = clasif_p1;
                        clasif_p2_arr[total_pac] = clasif_p2;
                        clasif_arr[total_pac] = clasif;
                        comp_arr[total_pac] = comp;

                        System.out.println();
                        System.out.println("========== RESUMEN DEL PACIENTE " + total_pac + " ==========");
                        System.out.println("TOTAL GENERAL: " + total_pac_);
                        System.out.println("PROMEDIO PERIODO 1: " + prom_p1);
                        System.out.println("PROMEDIO PERIODO 2: " + prom_p2);
                        System.out.println("PROMEDIO FINAL: " + prom_final);
                        System.out.println("REGISTROS RECHAZADOS: " + rech_pac);
                        System.out.println("REGISTROS ESPECIALES: " + esp_pac);
                        System.out.println("MAYOR PRIORIDAD: " + mayor_arr[total_pac]);
                        System.out.println("MENOR PRIORIDAD: " + menor_arr[total_pac]);
                        System.out.println("CLASIFICACION PERIODO 1: " + clasif_p1);
                        System.out.println("CLASIFICACION PERIODO 2: " + clasif_p2);
                        System.out.println("CLASIFICACION FINAL: " + clasif);
                        System.out.println("COMPARACION: " + comp);
                    }
                    break;

                case "2":
                    if (total_pac == 0) {
                        System.out.println("No existen pacientes registrados.");
                    } else {
                        System.out.println();
                        System.out.println("========== INFORME GENERAL ==========");

                        for (i = 1; i <= total_pac; i++) {
                            System.out.println();
                            System.out.println("-------- PACIENTE " + i + " --------");

                            for (p = 1; p <= 2; p++) {
                                System.out.println("PERIODO: " + p);
                                System.out.println("TOTAL: " + total_per[i][p]);
                                System.out.println("PROMEDIO: " + prom_per[i][p]);
                                System.out.println("MAYOR PRIORIDAD: " + mayor_per[i][p]);
                                System.out.println("MENOR PRIORIDAD: " + menor_per[i][p]);
                                System.out.println("RECHAZADOS: " + rech_per[i][p]);
                                System.out.println("ESPECIALES: " + esp_per[i][p]);
                                System.out.println("CLASIFICACION: " + clasif_per[i][p]);
                            }

                            System.out.println("TOTAL GENERAL: " + total_arr[i]);
                            System.out.println("PROMEDIO FINAL: " + prom_arr[i]);
                            System.out.println("RECHAZADOS: " + rech_arr[i]);
                            System.out.println("ESPECIALES: " + esp_arr[i]);
                            System.out.println("MAYOR PRIORIDAD: " + mayor_arr[i]);
                            System.out.println("MENOR PRIORIDAD: " + menor_arr[i]);
                            System.out.println("COMPARACION: " + comp_arr[i]);
                            System.out.println("CLASIFICACION FINAL: " + clasif_arr[i]);
                        }

                        pac_may = 1;
                        pac_men = 1;
                        reg_may = mayor_arr[1];
                        reg_men = menor_arr[1];
                        prom_may = prom_arr[1];
                        prom_men = prom_arr[1];
                        cod_may = 1;
                        cod_men = 1;

                        for (i = 2; i <= total_pac; i++) {
                            if (total_arr[i] > total_arr[pac_may]) {
                                pac_may = i;
                            }
                            if (total_arr[i] < total_arr[pac_men]) {
                                pac_men = i;
                            }
                            if (mayor_arr[i] > reg_may) {
                                reg_may = mayor_arr[i];
                                cod_may = i;
                            }
                            if (menor_arr[i] < reg_men) {
                                reg_men = menor_arr[i];
                                cod_men = i;
                            }
                            if (prom_arr[i] > prom_may) {
                                prom_may = prom_arr[i];
                            }
                            if (prom_arr[i] < prom_men) {
                                prom_men = prom_arr[i];
                            }
                        }

                        prom_gen = (float) total_gen / val_gen;
                        porc_esp = ((float) esp_gen / val_gen) * 100.0f;
                        porc_rech = ((float) rech_gen / (val_gen + rech_gen)) * 100.0f;

                        System.out.println();
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE PACIENTES: " + total_pac);
                        System.out.println("TOTAL DE REGISTROS PROCESADOS: " + total_gen);
                        System.out.println("TOTAL DE REGISTROS VALIDOS: " + val_gen);
                        System.out.println("TOTAL DE REGISTROS RECHAZADOS: " + rech_gen);
                        System.out.println("TOTAL DE REGISTROS ESPECIALES: " + esp_gen);
                        System.out.println("PROMEDIO GENERAL: " + prom_gen);

                        System.out.println();
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR PRIORIDAD: " + mayor_gen);
                        System.out.println("PACIENTE: " + cod_may);
                        System.out.println("MENOR PRIORIDAD: " + menor_gen);
                        System.out.println("PACIENTE: " + cod_men);

                        System.out.println();
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE REGISTROS ESPECIALES: " + porc_esp + "%");
                        System.out.println("PORCENTAJE DE REGISTROS RECHAZADOS: " + porc_rech + "%");

                        System.out.println();
                        System.out.println("========== CLASIFICACIONES ==========");
                        System.out.println("PRIORIDAD CRITICA: " + cont_crit);
                        System.out.println("PRIORIDAD ALTA: " + cont_alta);
                        System.out.println("PRIORIDAD MODERADA: " + cont_mod);
                        System.out.println("PRIORIDAD BAJA: " + cont_baja);
                        System.out.println("PRIORIDAD MUY BAJA: " + cont_muy_baja);

                        System.out.println();
                        System.out.println("========== COMPARACION DE PACIENTES ==========");
                        System.out.println("MAYOR TOTAL: PACIENTE " + pac_may);
                        System.out.println("TOTAL: " + total_arr[pac_may]);
                        System.out.println("MENOR TOTAL: PACIENTE " + pac_men);
                        System.out.println("TOTAL: " + total_arr[pac_men]);

                        System.out.println();
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: " + prom_may);
                        System.out.println("MENOR PROMEDIO: " + prom_men);
                    }
                    break;

                case "3":
                    System.out.println("Operacion finalizada.");
                    break;

                default:
                    System.out.println("ERROR: Opcion no valida.");
            }

            if (!opc.equals("3")) {
                System.out.println();
                System.out.println("========== MENU PRINCIPAL ==========");
                System.out.println("1) Ingresar mas pacientes");
                System.out.println("2) Consultar resultados generales");
                System.out.println("3) Salir");
                System.out.println("Seleccione una opcion: ");
                opc = sc.nextLine();
            }
        } while (!opc.equals("3"));

        System.out.println("Fin de la operacion.");
        sc.close();
    }
}
