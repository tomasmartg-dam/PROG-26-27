package ud1;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         CalculoAreaTerreno
 */
public class CalculoAreaTerreno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Valor de A: ");
        int a = sc.nextInt();
        System.out.println("Valor de B: ");
        int b = sc.nextInt();
        System.out.println("Valor de C: ");
        int c = sc.nextInt();

        double areaBCuadrado = b * c;
        double areaBTriangulo = ((a - c) * b) / 2;
        double areaBTotal = areaBCuadrado + areaBTriangulo;

        double areaA = areaBTotal;
        System.out.println("Valor de área de A: " + areaA);
        System.out.println("Valor triángulo área B: " + areaBTriangulo);
        System.out.println("Valor rectángulo área B: " + areaBCuadrado);
        sc.close();
    }
}
