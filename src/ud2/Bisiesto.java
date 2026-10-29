package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Bisiesto
 */
public class Bisiesto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Año: ");
        int anho = sc.nextInt();
        if ((anho % 400 == 0) || (anho % 100 != 0 && anho % 4 == 0)) {
            System.out.println("Es un año bisiesto");
        } else {
            System.out.println("No es año bisiesto");
        }
        sc.close();
    }
}
