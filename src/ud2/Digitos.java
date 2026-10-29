package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         Digitos
 */
public class Digitos {

    public static int numDigitos(int n) {
        int dig = 1;
        while (n / Math.powExact(10, dig) > 0) {
            dig++;
        }
        return dig;
    }

    public static int primerDigito(int n) {
        int num = n / (int) Math.pow(10, numDigitos(n - 1));
        return num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número:");
        int n = sc.nextInt();

        int dig = 1;
        while (n / Math.powExact(10, dig) > 0) {
            dig++;
        }
        for (int i = 1; i <= dig; i++) {
            int unDig = n % (int) Math.powExact(10, i) / (int) Math.pow(10, i - 1);
            System.out.println(unDig);
        }
        sc.close();
    }
}
