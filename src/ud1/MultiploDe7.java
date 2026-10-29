package ud1;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         MultiploDe7
 */
public class MultiploDe7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un número: ");
        int num = sc.nextInt();
        int diferenciaPara7 = (num >= 0) ? 7 - num % 7 : -(num % 7 + 7);
        String msg = diferenciaPara7 == 7 ? "El número es multiplo de 7"
                : "El número " + num + " no es múltiplo de 7, le falta sumarle: " + diferenciaPara7 + "\nAsí daría: "
                        + (num + diferenciaPara7) + " que sí es multiplo";
        System.out.println(msg);
        sc.close();
    }
}
