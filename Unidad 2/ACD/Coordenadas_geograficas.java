
import java.util.Scanner;

public class Coordenadas_geograficas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String coordenada;
        String[] datos;

        float x, y, tamano, angulo;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Ingrese las coordenadas del vector " + i + ":");
            coordenada = sc.nextLine();

            coordenada = coordenada.replace("(", "").replace(")", "");

            datos = coordenada.split(";");

            x = Float.parseFloat(datos[0].trim());
            y = Float.parseFloat(datos[1].trim());

            tamano = (float) Math.sqrt(x * x + y * y);

            angulo = (float) Math.toDegrees(
                Math.atan(Math.abs(x) / Math.abs(y))
            );

            System.out.println("X: " + x);
            System.out.println("Y: " + y);

            if (x > 0 && y > 0) {
                System.out.println("Cuadrante: NE");
                System.out.println("Rumbo: N" + angulo + "E");

            } else if (x < 0 && y > 0) {
                System.out.println("Cuadrante: NO");
                System.out.println("Rumbo: N" + angulo + "O");

            } else if (x > 0 && y < 0) {
                System.out.println("Cuadrante: SE");
                System.out.println("Rumbo: S" + angulo + "E");

            } else if (x < 0 && y < 0) {
                System.out.println("Cuadrante: SO");
                System.out.println("Rumbo: S" + angulo + "O");

            } else {
                System.out.println("El vector esta sobre un eje.");
            }

            System.out.println("Tamaño del vector: " + tamano);
        }

        sc.close();
    }
}
