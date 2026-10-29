package ud2;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         E0202
 */
public class E0202 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Primer número entero: ");
        int num1 = sc.nextInt();
        System.out.println("Segundo número entero: ");
        int num2 = sc.nextInt();
        if (num1 == num2) {
            System.out.println("Son iguales");
        } else {
            System.out.println("No son iguales");
        }
        sc.close();
    }
}
