package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         DistanciaEntreDosPuntos
 */

public class DistanciaEntreDosPuntos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserta valor de x1: ");
        double x1 = sc.nextDouble();
        System.out.println("Inserta valor de x2: ");
        double x2 = sc.nextDouble();
        System.out.println("Inserta valor de y1: ");
        double y1 = sc.nextDouble();
        System.out.println("Inserta valor de y2: ");
        double y2 = sc.nextDouble();
        double distancia = Math.sqrt(Math.pow(y2 - y1, 2) + Math.pow(x2 - x1, 2));

        System.out.printf("La distancia entre dos puntos es de: %.2f metros de distancia", Math.abs(distancia));
        sc.close();
    }
}
