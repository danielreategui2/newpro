
import java.util.Scanner;

public class Ape_6_y_7 {
    public static void main(String[] args) {

        float indiv_test, group_work, final_test, nota;
        String desempeno = "", estado = "";
        float EVALUACION = 0.3f;
        float TRABAJO = 0.3f;
        float EV_FINAL = 0.4f;

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la nota de la evaluacion individual: ");
        indiv_test = sc.nextFloat();

        if (indiv_test >= 0.00 && indiv_test <= 10.00) {

            System.out.println("Ingrese la nota del trabajo grupal: ");
            group_work = sc.nextFloat();

            if (group_work >= 0.00 && group_work <= 10.00) {

                System.out.println("Ingrese la nota de la evaluacion final: ");
                final_test = sc.nextFloat();

                if (final_test >= 0.00 && final_test <= 10.00) {

                    // Calculo del promedio ponderado
                    nota = (indiv_test * EVALUACION)+(group_work * TRABAJO)+(final_test * EV_FINAL);
                    if (nota >= 7) {
                        estado = "APROBO!!";
                        if (nota >= 9.0) {
                            desempeno = "Excelente";
                            System.out.println("¡FELICITACIONES! Rendimiento sobresaliente.");
                        }
                        if (nota >= 8.0 && nota <= 8.99) {
                            desempeno = "Muy bueno";
                        }
                        if (nota >= 7.0 && nota <= 7.99) {
                            desempeno = "Bueno";
                        }
                    } else {
                        estado = "REPROBO!!!";
                        System.out.println("El estudiante requiere refuerzo academico.");
                        if (nota >= 5.0 && nota <= 6.99) {
                            desempeno = "Regular";
                        }
                        if (nota <= 4.99) {
                            desempeno = "Deficiente";
                        }
                    }
                    System.out.println("\n----- Boleta de Calificaciones -----");
                    System.out.println("Evaluacion Individual: " + indiv_test);
                    System.out.println("Trabajo Grupal: " + group_work);
                    System.out.println("Evaluacion Final: " + final_test);
                    System.out.println("Promedio Ponderado: " + nota);
                    System.out.println("Desempeño: " + desempeno);
                    System.out.println("Estado: " + estado);

                } else {
                    System.out.println("Error: Nota fuera del rango");
                }

            } else {
                System.out.println("Error: Nota fuera del rango");
            }

        } else {
            System.out.println("Error: Nota fuera del rango");
        }

        sc.close();
    }
}
