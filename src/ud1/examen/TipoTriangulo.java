package ud1.examen;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         TipoTriangulo
 */
public class TipoTriangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Lado 1: ");
        double lado1 = sc.nextDouble();
        System.out.println("Lado 2: ");
        double lado2 = sc.nextDouble();
        System.out.println("Lado 3: ");
        double lado3 = sc.nextDouble();

        /*
         * boolean esEqui = lado1 == lado2 && lado2 == lado3;
         * boolean esEsca = lado1 != lado2 && lado1 != lado3 && lado2 != lado3;
         * 
         * String tipoTriangulo = esEqui ? "Equilátero" : esEsca ? "Escaleno" :
         * "Isósceles";
         */

        String msg = (lado1 == lado2) && (lado2 == lado3) ? "Triángulo Equilatero"
                : ((lado1 != lado2) && (lado1 == lado3)) || ((lado1 != lado3) && (lado1 == lado2))
                        || ((lado2 != lado3) && (lado2 == lado1)) || ((lado2 != lado1) && (lado2 == lado3))
                                ? "Triángulo Isósceles"
                                : "Triángulo Escaleno";
        System.out.println(msg);
        sc.close();
    }
}
