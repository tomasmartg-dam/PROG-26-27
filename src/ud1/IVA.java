package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martníez Gallo
 * 
 * 
 * 
 *         IVA
 */

public class IVA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la base imponible de tu producto: ");
        int baseIVA = sc.nextInt();
        double iva = baseIVA / 100;
        System.out.println();
        sc.close();
    }
}
