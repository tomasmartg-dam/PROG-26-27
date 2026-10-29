package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         MayorOIguales
 */
public class MayorOIguales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Primer número: ");
        double num1 = sc.nextDouble();
        System.out.println("Segundo número: ");
        double num2 = sc.nextDouble();
        if (num1 > num2) {
            System.out.println("El primero es mayor que el segundo");
        } else if (num1 < num2) {
            System.out.println("El segundo es mayor que el primero");
        } else {
            System.out.println("Son iguales");
        }
        sc.close();
    }
}
