package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         ContarCifras
 */
public class ContarCifras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número entero entre 0 y 99999:");
        int num = sc.nextInt();
        int cifras = 0;
        if (num >= 0 && num <= 99999) {
            if (num == 0) {
                cifras = 1;
                System.out.println(num + " tiene " + cifras + " cifras");
            } else if (num % 10000 == 0 || num / 10000 >= 1) {
                cifras = 5;
                System.out.println(num + " tiene " + cifras + " cifras");
            } else if (num % 1000 == 0 || num / 1000 >= 1) {
                cifras = 4;
                System.out.println(num + " tiene " + cifras + " cifras");
            } else if (num % 100 == 0 || num / 100 >= 1) {
                cifras = 3;
                System.out.println(num + " tiene " + cifras + " cifras");
            } else if (num % 10 == 0 || num / 10 >= 1) {
                cifras = 2;
                System.out.println(num + " tiene " + cifras + " cifras");
            } else {
                cifras = 1;
                System.out.println(num + " tiene " + cifras + " cifras");
            }
        } else {
            System.out.println("Número no válido");
        }
        sc.close();
    }
}
