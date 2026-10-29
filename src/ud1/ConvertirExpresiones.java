package ud1;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 */

//import java.util.Locale;
import java.util.Scanner;

public class ConvertirExpresiones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // sc.useLocale(Locale.US);
        System.out.println("Dame el valor de x: ");
        double x = sc.nextDouble();
        System.out.println("Dame el valor de y: ");
        double y = sc.nextDouble();
        sc.close();

        double a = (3. / 2) + (4. / 3);
        System.out.printf("La operación a) resulta en --> %.2f %n", a);
        double b = (1 / x - 5) - ((3 * x * y) / 4);
        System.out.printf("La operación b) resulta en --> %.2f ", b);
    }
}