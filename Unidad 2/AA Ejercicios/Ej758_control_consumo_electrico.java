
import java.util.Scanner;

public class Ej758_control_consumo_electrico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_nuevos = 0, n_med = 0, i = 0, j = 0, per = 0, reg = 0;
        int op_ = 1, val_ = 0, rech_ = 0, esp_ = 0;
        int tot_ = 0, may_ = 0, men_ = 0;
        int tot_gen = 0, val_gen = 0, rech_gen = 0, esp_gen = 0;
        int may_gen = 0, men_gen = 0, med_may = 0, med_men = 0;
        int per_may = 0, per_men = 0;
        int may_med = 0, men_med = 0, cod_may = 0, cod_men = 0;
        int cont_muy_alto = 0, cont_alto = 0, cont_moderado = 0;
        int cont_bajo = 0, cont_muy_bajo = 0;
        int total_reg = 0;

        float prom_ = 0.0f, prom_gen = 0.0f, prom_med = 0.0f;
        float porc_esp = 0.0f, porc_rech = 0.0f;
        float mayor_prom = 0.0f, menor_prom = 0.0f;

        String ent_ = "", clas_ = "", comp_ = "";
        boolean hay_datos = false;

        int[][][] consumo = new int[1001][3][6];
        int[][] tot_per = new int[1001][3];
        float[][] prom_per = new float[1001][3];
        int[][] may_per = new int[1001][3];
        int[][] men_per = new int[1001][3];
        int[][] rech_per = new int[1001][3];
        int[][] esp_per = new int[1001][3];
        String[][] clas_per = new String[1001][3];

        int[] tot_med_arr = new int[1001];
        float[] prom_med_arr = new float[1001];
        String[] comp_arr = new String[1001];

        do {
            System.out.println();
            System.out.println("======================================");
            System.out.println("     SISTEMA DE CONSUMO ELECTRICO");
            System.out.println("======================================");
            System.out.println("1. Ingresar nuevos medidores");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion: ");

            op_ = Integer.parseInt(sc.nextLine());

            while (op_ < 1 || op_ > 3) {
                System.out.println("ERROR: Seleccione una opcion entre 1 y 3.");
                op_ = Integer.parseInt(sc.nextLine());
            }

            switch (op_) {
                case 1:
                    if (n_med == 0) {
                        System.out.println("Ingrese cuantos medidores existen: ");
                    } else {
                        System.out.println("Ingrese cuantos medidores adicionales desea ingresar: ");
                    }

                    ent_ = sc.nextLine();
                    n_nuevos = Integer.parseInt(ent_);

                    while (n_nuevos <= 0 || n_med + n_nuevos > 1000) {
                        System.out.println("ERROR: Ingrese una cantidad mayor a cero.");
                        System.out.println("No puede superar los 1000 medidores.");
                        ent_ = sc.nextLine();
                        n_nuevos = Integer.parseInt(ent_);
                    }

                    for (j = 1; j <= n_nuevos; j++) {
                        n_med++;
                        tot_med_arr[n_med] = 0;

                        System.out.println();
                        System.out.println("========== MEDIDOR " + n_med + " ==========");

                        for (per = 1; per <= 2; per++) {
                            tot_ = 0;
                            may_ = 0;
                            men_ = 0;
                            val_ = 0;
                            rech_ = 0;
                            esp_ = 0;

                            System.out.println();
                            System.out.println("========== PERIODO " + per + " ==========");
                            System.out.println("Ingrese los 5 registros de consumo.");
                            System.out.println("Rango permitido: 1 a 1000 kWh.");

                            for (i = 1; i <= 5; i++) {
                                do {
                                    System.out.println("Ingrese el registro " + i + ": ");
                                    ent_ = sc.nextLine();
                                } while (ent_.isEmpty());

                                reg = Integer.parseInt(ent_);

                                while (reg < 1 || reg > 1000) {
                                    System.out.println("ERROR: Consumo fuera del rango permitido.");
                                    rech_++;
                                    rech_gen++;

                                    do {
                                        System.out.println("Ingrese nuevamente el registro " + i + ": ");
                                        ent_ = sc.nextLine();
                                    } while (ent_.isEmpty());

                                    reg = Integer.parseInt(ent_);
                                }

                                val_++;
                                val_gen++;
                                total_reg++;

                                consumo[n_med][per][i] = reg;
                                tot_ += reg;

                                if (i == 1) {
                                    may_ = reg;
                                    men_ = reg;
                                } else {
                                    if (reg > may_) {
                                        may_ = reg;
                                    }

                                    if (reg < men_) {
                                        men_ = reg;
                                    }
                                }

                                if (reg == 1000) {
                                    esp_++;
                                    esp_gen++;
                                }

                                if (total_reg == 1) {
                                    may_gen = reg;
                                    men_gen = reg;
                                    med_may = n_med;
                                    med_men = n_med;
                                    per_may = per;
                                    per_men = per;
                                } else {
                                    if (reg > may_gen) {
                                        may_gen = reg;
                                        med_may = n_med;
                                        per_may = per;
                                    }

                                    if (reg < men_gen) {
                                        men_gen = reg;
                                        med_men = n_med;
                                        per_men = per;
                                    }
                                }
                            }

                            prom_ = tot_ / (float) val_;

                            if (prom_ >= 800) {
                                clas_ = "Consumo muy alto";
                                cont_muy_alto++;
                            } else if (prom_ >= 600) {
                                clas_ = "Consumo alto";
                                cont_alto++;
                            } else if (prom_ >= 400) {
                                clas_ = "Consumo moderado";
                                cont_moderado++;
                            } else if (prom_ >= 200) {
                                clas_ = "Consumo bajo";
                                cont_bajo++;
                            } else {
                                clas_ = "Consumo muy bajo";
                                cont_muy_bajo++;
                            }

                            tot_per[n_med][per] = tot_;
                            prom_per[n_med][per] = prom_;
                            may_per[n_med][per] = may_;
                            men_per[n_med][per] = men_;
                            rech_per[n_med][per] = rech_;
                            esp_per[n_med][per] = esp_;
                            clas_per[n_med][per] = clas_;

                            tot_med_arr[n_med] += tot_;
                            tot_gen += tot_;

                            System.out.println();
                            System.out.println("------ INFORME PARCIAL ------");
                            System.out.println("MEDIDOR: " + n_med);
                            System.out.println("PERIODO: " + per);
                            System.out.println("TOTAL PROCESADO: " + tot_ + " kWh");
                            System.out.println("REGISTROS VALIDOS: " + val_);
                            System.out.println("REGISTROS RECHAZADOS: " + rech_);
                            System.out.println("REGISTROS ESPECIALES: " + esp_);
                            System.out.println("PROMEDIO: " + prom_ + " kWh");
                            System.out.println("MAYOR CONSUMO: " + may_ + " kWh");
                            System.out.println("MENOR CONSUMO: " + men_ + " kWh");
                            System.out.println("CLASIFICACION: " + clas_);
                        }

                        prom_ = (prom_per[n_med][1] + prom_per[n_med][2]) / 2.0f;
                        tot_ = tot_per[n_med][1] + tot_per[n_med][2];

                        if (tot_per[n_med][2] > tot_per[n_med][1]) {
                            comp_ = "El consumo aumento";
                        } else if (tot_per[n_med][2] < tot_per[n_med][1]) {
                            comp_ = "El consumo disminuyo";
                        } else {
                            comp_ = "El consumo se mantuvo";
                        }

                        if (n_med == 1) {
                            may_med = tot_med_arr[n_med];
                            men_med = tot_med_arr[n_med];
                            cod_may = n_med;
                            cod_men = n_med;
                        } else {
                            if (tot_med_arr[n_med] > may_med) {
                                may_med = tot_med_arr[n_med];
                                cod_may = n_med;
                            }

                            if (tot_med_arr[n_med] < men_med) {
                                men_med = tot_med_arr[n_med];
                                cod_men = n_med;
                            }
                        }

                        prom_med = tot_ / 10.0f;
                        prom_med_arr[n_med] = prom_med;
                        comp_arr[n_med] = comp_;

                        System.out.println();
                        System.out.println("========== RESUMEN DEL MEDIDOR ==========");
                        System.out.println("MEDIDOR: " + n_med);
                        System.out.println("TOTAL PERIODO 1: " + tot_per[n_med][1]);
                        System.out.println("TOTAL PERIODO 2: " + tot_per[n_med][2]);
                        System.out.println("TOTAL GENERAL: " + tot_);
                        System.out.println("PROMEDIO GENERAL: " + prom_med);
                        System.out.println("COMPARACION: " + comp_);
                    }

                    hay_datos = true;

                    System.out.println();
                    System.out.println("Procesamiento finalizado.");
                    System.out.println("Seleccione la opcion 2 para consultar el informe general.");
                    break;

                case 2:
                    if (!hay_datos) {
                        System.out.println("ERROR: Primero debe ingresar medidores.");
                    } else {
                        System.out.println();
                        System.out.println("========== INFORME GENERAL ==========");

                        for (i = 1; i <= n_med; i++) {
                            System.out.println();
                            System.out.println("-------- MEDIDOR " + i + " --------");

                            for (per = 1; per <= 2; per++) {
                                System.out.println("PERIODO: " + per);

                                for (reg = 1; reg <= 5; reg++) {
                                    System.out.println("REGISTRO " + reg + ": " + consumo[i][per][reg] + " kWh");
                                }

                                System.out.println("TOTAL: " + tot_per[i][per] + " kWh");
                                System.out.println("PROMEDIO: " + prom_per[i][per] + " kWh");
                                System.out.println("MAYOR: " + may_per[i][per] + " kWh");
                                System.out.println("MENOR: " + men_per[i][per] + " kWh");
                                System.out.println("RECHAZADOS: " + rech_per[i][per]);
                                System.out.println("ESPECIALES: " + esp_per[i][per]);
                                System.out.println("CLASIFICACION: " + clas_per[i][per]);
                            }

                            System.out.println("TOTAL DEL MEDIDOR: " + tot_med_arr[i]);
                            System.out.println("PROMEDIO DEL MEDIDOR: " + prom_med_arr[i]);
                            System.out.println("COMPARACION: " + comp_arr[i]);
                        }

                        mayor_prom = prom_med_arr[1];
                        menor_prom = prom_med_arr[1];
                        med_may = 1;
                        med_men = 1;

                        for (i = 2; i <= n_med; i++) {
                            if (prom_med_arr[i] > mayor_prom) {
                                mayor_prom = prom_med_arr[i];
                                med_may = i;
                            }

                            if (prom_med_arr[i] < menor_prom) {
                                menor_prom = prom_med_arr[i];
                                med_men = i;
                            }
                        }

                        prom_gen = tot_gen / (float) val_gen;
                        porc_esp = (esp_gen * 100.0f) / val_gen;

                        if (val_gen + rech_gen > 0) {
                            porc_rech = (rech_gen * 100.0f) / (val_gen + rech_gen);
                        } else {
                            porc_rech = 0.0f;
                        }

                        System.out.println();
                        System.out.println("========== ESTADISTICAS GENERALES ==========");
                        System.out.println("TOTAL DE MEDIDORES: " + n_med);
                        System.out.println("TOTAL GENERAL: " + tot_gen + " kWh");
                        System.out.println("PROMEDIO GENERAL: " + prom_gen + " kWh");
                        System.out.println("REGISTROS VALIDOS: " + val_gen);
                        System.out.println("REGISTROS RECHAZADOS: " + rech_gen);
                        System.out.println("REGISTROS ESPECIALES: " + esp_gen);

                        System.out.println();
                        System.out.println("========== VALORES EXTREMOS ==========");
                        System.out.println("MAYOR CONSUMO: " + may_gen + " kWh");
                        System.out.println("MEDIDOR: " + med_may);
                        System.out.println("PERIODO: " + per_may);
                        System.out.println("MENOR CONSUMO: " + men_gen + " kWh");
                        System.out.println("MEDIDOR: " + med_men);
                        System.out.println("PERIODO: " + per_men);

                        System.out.println();
                        System.out.println("========== PORCENTAJES ==========");
                        System.out.println("PORCENTAJE DE REGISTROS ESPECIALES: " + porc_esp + "%");
                        System.out.println("PORCENTAJE DE REGISTROS RECHAZADOS: " + porc_rech + "%");

                        System.out.println();
                        System.out.println("========== CLASIFICACIONES ==========");
                        System.out.println("CONSUMO MUY ALTO: " + cont_muy_alto);
                        System.out.println("CONSUMO ALTO: " + cont_alto);
                        System.out.println("CONSUMO MODERADO: " + cont_moderado);
                        System.out.println("CONSUMO BAJO: " + cont_bajo);
                        System.out.println("CONSUMO MUY BAJO: " + cont_muy_bajo);

                        System.out.println();
                        System.out.println("========== COMPARACION ENTRE MEDIDORES ==========");
                        System.out.println("MEDIDOR CON MAYOR CONSUMO: " + cod_may);
                        System.out.println("TOTAL: " + may_med + " kWh");
                        System.out.println("MEDIDOR CON MENOR CONSUMO: " + cod_men);
                        System.out.println("TOTAL: " + men_med + " kWh");

                        System.out.println();
                        System.out.println("========== COMPARACION DE PROMEDIOS ==========");
                        System.out.println("MAYOR PROMEDIO: MEDIDOR " + med_may);
                        System.out.println("PROMEDIO: " + mayor_prom);
                        System.out.println("MENOR PROMEDIO: MEDIDOR " + med_men);
                        System.out.println("PROMEDIO: " + menor_prom);
                    }
                    break;

                case 3:
                    System.out.println("Gracias por utilizar el sistema.");
                    System.out.println("Programa finalizado correctamente.");
                    break;
            }
        } while (op_ != 3);

        sc.close();
    }
}
