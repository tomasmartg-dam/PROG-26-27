package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         FarenheitACelsius
 */
public class FarenheitACelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame los grados F: ");
        double farenheit = sc.nextDouble();
        double celsius = (5 / 9.) * (farenheit - 32);
        System.out.println(farenheit + " grados farenheit son " + celsius + " grados celsius");
        sc.close();
    }
}
