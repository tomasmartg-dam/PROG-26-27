package ud2;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 * 
 *         ExcepcionTiposEntrada
 */
public class ExcepcionTiposEntrada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        boolean error = true;
        while (error == true) {
            try {
                System.out.print("Número entero: ");
                n = sc.nextInt();
                error = false;
            } catch (InputMismatchException e) {
                System.out.println("Introduce un número entero melón");
                error = true;
                sc.next();
            }
        }
        System.out.println("Número bien puesto: " + n);

        darExcepcion(5);
        darExcepcion(3);

        sc.close();
    }

    public static String darExcepcion(int n) {
        boolean falla = true;
        while (falla == true) {
            try {
                falla = false;
                String msg = "a";
                return msg;
            } catch (InputMismatchException e) {
                System.out.println("Pon bien el número");
                darExcepcion(n);
                falla = true;
                return e.getMessage();
            }
        }
        return "a";
    }
}
