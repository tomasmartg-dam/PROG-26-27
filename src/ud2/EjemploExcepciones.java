package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         EjemploExcepciones
 */
public class EjemploExcepciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("a:");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("acabouse - " + n);
        sc.close();
    }
}
