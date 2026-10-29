package ud2;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         E0201
 */
public class ParImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número entero: ");
        int numero = sc.nextInt();
        if (numero % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("No es par");
        }
        sc.close();
    }
}
