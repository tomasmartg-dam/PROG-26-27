package ud2;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         E0204_CasiCero
 */
public class CasiCero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número decimal: ");
        double num = sc.nextDouble();
        if ((num < 1 && num > -1) && num != 0) {
            System.out.println("Es un número casi-cero");
        } else if (num == 0) {
            System.out.println("El número es cero");
        } else {
            System.out.println("No es un número casi-cero");
        }
        sc.close();
    }
}
