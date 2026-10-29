package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         EcuacionGrado2
 */
public class EcuacionGrado2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Valor a:");
        double a = sc.nextDouble();
        System.out.println("Valor b:");
        double b = sc.nextDouble();
        System.out.println("Valor c:");
        double c = sc.nextDouble();
        double discriminante = Math.sqrt(Math.pow(b, 2) - 4 * a * c);

        double x1 = (-b + discriminante) / (2 * a);
        double x2 = (-b - discriminante) / (2 * a);
        if (discriminante >= 0) {
            System.out.println("Primer valor de x: " + x1);
            System.out.println("Segundo valor de x: " + x2);
        } else {
            System.out.println("Ecuación no válida");
        }

        sc.close();
    }
}
