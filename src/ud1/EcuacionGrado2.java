package ud1;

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

        double x1 = (-b + discriminante) / 2 * a;
        String msg1 = discriminante >= 0 ? "Valor de x1: " + x1 : "x1 no tiene solución";
        System.out.println(msg1);

        double x2 = (-b - discriminante) / 2 * a;
        String msg2 = discriminante >= 0 ? "Valor de x2: " + x2 : "x2 no tiene solución";
        System.out.println(msg2);
        sc.close();
    }
}
