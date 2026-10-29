package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         E0205
 */
public class Ordenar3Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número 1:");
        int num1 = sc.nextInt();
        System.out.println("Número 2: ");
        int num2 = sc.nextInt();
        System.out.println("Número 3:");
        int num3 = sc.nextInt();

        if (num1 > num2) {
            if (num1 > num3) {
                if (num2 > num3) {// a b c
                    System.out.println(num1 + " " + num2 + " " + num3);
                } else {// a c b
                    System.out.println(num1 + " " + num3 + " " + num2);
                }
            } else {// c a b
                System.out.println(num3 + " " + num1 + " " + num2);
            }
        } else if (num2 > num3) {
            if (num3 > num1) { // b c a
                System.out.println(num2 + " " + num3 + " " + num1);
            } else { // b a c
                System.out.println(num2 + " " + num1 + " " + num3);
            }
        } else { // c b a
            System.out.println(num3 + " " + num2 + " " + num1);
        }

        sc.close();
    }
}
