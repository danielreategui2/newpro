import java.util.Scanner;

/**
 * Práctica: Conversión de coordenadas rectangulares a geográficas (r, θ).
 *
 * Objetivo: desarrollar un programa en Java que reciba coordenadas
 * rectangulares ingresadas como (x, y), con o sin decimales, y las
 * transforme a coordenadas geográficas (radio y ángulo), repitiendo el proceso
 * hasta que el usuario escriba 'salir'. No se guardan las transformaciones.
 */
public class RectangularGeografica {

    // Formato aceptado: (x, y) o (x; y), con signo y decimales opcionales
    private static final String PATRON =
            "\\(\\s*-?\\d+(\\.\\d+)?\\s*[,;]\\s*-?\\d+(\\.\\d+)?\\s*\\)";

    /** Convierte un texto como "-7.8" o " 5 " en número, ignorando caracteres que no sean parte del número. */
    public double trasformarTextoNumero(String cadena) {
        String num = "";
        for (int j = 0; j < cadena.length(); j++) {
            char c = cadena.charAt(j);
            if (Character.isDigit(c) || c == '.' || c == '-') {
                num = num + c;
            }
        }
        return Double.parseDouble(num);
    }

    /** Indica si el texto tiene el formato (x, y). */
    public boolean esFormatoValido(String cadena) {
        return cadena.matches(PATRON);
    }

    /** Separa "(x, y)" y devuelve {x, y}. Se asume que el formato ya fue validado. */
    public double[] extraerCoordenadas(String cadena) {
        double x = 0.0;
        double y = 0.0;
        String aux = "";

        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            if (c == ',' || c == ';') {
                x = trasformarTextoNumero(aux);
                aux = "";
            } else {
                aux = aux + c;
            }
        }
        y = trasformarTextoNumero(aux);
        return new double[]{x, y};
    }

    /** Radio: r = √(x² + y²) */
    public double calcularRadio(double x, double y) {
        return Math.sqrt(x * x + y * y);
    }

    /** Ángulo en grados, en el rango (-180, 180], usando atan2 para respetar el cuadrante. */
    public double calcularAngulo(double x, double y) {
        return Math.toDegrees(Math.atan2(y, x));
    }

    public static void presentarObjetivo() {
        System.out.println("=====================================================");
        System.out.println(" PRÁCTICA: CONVERSIÓN DE COORDENADAS RECTANGULARES");
        System.out.println("           A COORDENADAS GEOGRÁFICAS");
        System.out.println("=====================================================");
        System.out.println("Objetivo: transformar un punto rectangular (x, y) a");
        System.out.println("coordenadas geográficas (r, θ), con decimales.");
        System.out.println("Ejemplo de entrada: (5, 7.8)");
        System.out.println("Escriba 'salir' para terminar.");
        System.out.println("-----------------------------------------------------");
    }

    public static void main(String[] args) {
        RectangularPolar rp = new RectangularPolar();
        Scanner sc = new Scanner(System.in);
        String entrada;

        presentarObjetivo();

        while (true) {
            System.out.print("\nIngrese las coordenadas (x, y): ");
            entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            if (!rp.esFormatoValido(entrada)) {
                System.out.println("Entrada inválida. Use el formato (x, y), por ejemplo (3, 4.5).");
                continue;
            }

            double[] punto = rp.extraerCoordenadas(entrada);
            double x = punto[0];
            double y = punto[1];

            double r = rp.calcularRadio(x, y);
            double theta = rp.calcularAngulo(x, y);

            System.out.println("Rectangulares: x = " + x + "  y = " + y);
            System.out.printf("Geográficas:   r = %.4f  θ = %.4f°%n", r, theta);
        }

        sc.close();
    }
}