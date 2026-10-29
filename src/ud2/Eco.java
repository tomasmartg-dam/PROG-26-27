package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         Eco
 */
public class Eco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int n = sc.nextInt();
        while (n > 0) {
            System.out.println("Eco...");
            n--;
        }
        sc.close();

        eco(3);
    }

    public static void eco(int n) {
        while (n > 0) {
            System.out.println("Eco...");
            n--;
        }
    }
}
