package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Capicua
 */
public class Capicua {

    public static boolean esCapicua(long n) {
        if (n < 0) {
            return false;
        }
        long num = n;
        long invertido = 0;

        while (n > 0) {
            long digito = n % 10;
            invertido = invertido * 10 + digito;
            n /= 10;
        }

        return num == invertido;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de 0 a 99999: ");
        int n = sc.nextInt();

        if (n < 0 || n > 99999) {
            System.out.println("Número inválido");
        } else if (n > 0 && n < 10) {
            System.out.println("Tiene una sola cifra así que como tal es capicua pero porq no hay otro número");
        } else if (n > 9 && n <= 99) {
            int d1 = n / 10;
            int d2 = n % 10;
            if (d1 == d2) {
                System.out.println("Es capicua");
            } else {
                System.out.println("No es capicua");
            }
        } else if (n >= 100 && n <= 999) {
            int d1 = n / 100;
            int d3 = n % 10;
            if (d1 == d3) {
                System.out.println("Es capicua");
            } else {
                System.out.println("No es capicua");
            }
        } else if (n >= 1000 && n <= 9999) {
            int d1 = n / 1000;
            int d2 = n / 100 % 10;
            int d3 = n / 10 % 10;
            int d4 = n % 10;
            if (d1 == d4 && d2 == d3) {
                System.out.println("Es capicua");
            } else {
                System.out.println("No es capicua");
            }
        } else if (n >= 10000 && n <= 99999) {
            int d1 = n / 10000;
            int d2 = n / 1000 % 10;
            int d3 = n / 100 % 10;
            int d4 = n / 10 % 10;
            int d5 = n % 10;
            if (d1 == d3 && d5 == d3 && d2 == d4) {
                System.out.println("Es capicua");
            } else {
                System.out.println("No es capicua");
            }
        }
        System.out.println(esCapicua(1989881));

        sc.close();
    }
}
