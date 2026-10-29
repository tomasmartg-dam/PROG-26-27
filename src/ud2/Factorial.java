package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         Factorial
 */
public class Factorial {
    public static long factorialIterativo(int n) {
        long factorial = 1;

        if (n == 0) {
            factorial = 1;
        } else {
            for (int i = 1; i <= n; i++) {
                factorial = factorial * i;
            }
        }

        return factorial;
    }

    public static long factorialRecursivo(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorialRecursivo(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número:");
        long num = sc.nextLong();
        for (long i = num - 1; i > 0; i--) {
            num = num * (i);
        }
        System.out.println("Factorial: " + num);
        sc.close();

        System.out.println(factorialIterativo(5));
        System.out.println(factorialRecursivo(5));
    }
}
