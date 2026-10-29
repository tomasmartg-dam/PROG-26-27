package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         CelsiusAFarenheit
 */
public class CelsiusAFarenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime los grados ºC: ");
        double celsius = sc.nextDouble();
        double farenheit = celsius * (9. / 5) + 32;
        System.out.printf("%.2f grados celsius son %.2f grados farenheit", celsius, farenheit);
        sc.close();
    }
}
