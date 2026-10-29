package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         Triangulo
 */

public class Triangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame la base del triángulo: ");
        double base = sc.nextDouble();
        System.out.println("Dame la altura del triángulo: ");
        double altura = sc.nextDouble();
        double area = (base * altura) / 2;
        System.out.printf("El área del triángulo es: %.2f metros cuadrados", area);
        sc.close();
    }
}
