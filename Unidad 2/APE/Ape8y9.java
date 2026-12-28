
import java.util.Scanner;

public class Ape8y9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float x = 0.0f;
        float y = 0.0f;
        float longitud = 0.0f;
        float angulo = 0.0f;

        String coordenadas = "";
        String caracter = "";
        String dt1 = "";
        String dt2 = "";
        String direccion = "";

        int i = 0;
        boolean separador = false;

        System.out.println("Para finalizar escriba: salir");

        do {

            x = 0;
            y = 0;
            dt1 = "";
            dt2 = "";
            coordenadas = "";
            caracter = "";
            separador = false;

            System.out.println("Ingrese las coordenadas rectangulares");
            System.out.println("Recuerde separar los ejes con ;");

            coordenadas = sc.nextLine();

            if (!coordenadas.equalsIgnoreCase("salir")) {

                for (i = 0; i < coordenadas.length(); i++) {

                    caracter = coordenadas.substring(i, i + 1);

                    if (caracter.equals(";")) {

                        separador = true;

                    } else {

                        if (caracter.compareTo("0") >= 0 && caracter.compareTo("9") <= 0) {

                            if (separador == false) {
                                dt1 =  dt1 + caracter;
                            } else {
                                dt2 = dt2 + caracter;
                            }

                        } else {

                            if (caracter.equals(".") || caracter.equals(",")) {

                                if (separador == false) {
                                    dt1 =  dt1 + ".";
                                } else {
                                    dt2 = dt2 + ".";
                                }

                            } else {

                                if (caracter.equals("-")) {

                                    if (separador == false) {

                                        if  (dt1.equals("")) {
                                            dt1 =  dt1 + caracter;
                                        }

                                    } else {

                                        if (dt2.equals("")) {
                                            dt2 = dt2 + caracter;
                                        }

                                    }

                                }

                            }

                        }

                    }

                }

                if (separador == true && !dt1.equals("") && !dt2.equals("")) {

                    try {

                        x = Float.parseFloat(dt1);
                        y = Float.parseFloat(dt2);

                        longitud = (float) Math.sqrt((x * x) + (y * y));

                        System.out.println("Longitud del vector: " + longitud);

                        if (x == 0 && y == 0) {

                            System.out.println("El vector no tiene direccion ni angulo");

                        } else {

                            if (x == 0) {

                                if (y > 0) {
                                    angulo = 90;
                                } else {
                                    angulo = 270;
                                }

                            } else {

                                angulo = (float)(Math.atan(y / x) * 180 / Math.PI);

                                if (x < 0) {

                                    angulo = angulo + 180;

                                } else {

                                    if (y < 0) {
                                        angulo = angulo + 360;
                                    }

                                }

                            }

                            if (x > 0 && y > 0) {
                                direccion = "Noreste";
                            }

                            if (x < 0 && y > 0) {
                                direccion = "Noroeste";
                            }

                            if (x < 0 && y < 0) {
                                direccion = "Suroeste";
                            }

                            if (x > 0 && y < 0) {
                                direccion = "Sureste";
                            }

                            if (x > 0 && y == 0) {
                                direccion = "Este";
                            }

                            if (x < 0 && y == 0) {
                                direccion = "Oeste";
                            }

                            if (x == 0 && y > 0) {
                                direccion = "Norte";
                            }

                            if (x == 0 && y < 0) {
                                direccion = "Sur";
                            }

                            System.out.println("Direccion: " + direccion);
                            System.out.println("Angulo: " + angulo + " grados");

                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Error: coordenadas incorrectas");

                    }

                } else {

                    System.out.println("Error: coordenadas incorrectas");

                }

            }

        } while (!coordenadas.equalsIgnoreCase("salir"));

        System.out.println("Programa finalizado");

        sc.close();

    }

}
