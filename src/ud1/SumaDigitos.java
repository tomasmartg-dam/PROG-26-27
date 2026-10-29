package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         SumaDigitos
 */
public class SumaDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un número de 3 cifras: ");

        int num = sc.nextInt();
        int digitoIzq = num / 100;
        int digitoMid = (num % 100) / 10;
        int digitoDer = num % 10;
        int sumaDigitos = digitoIzq + digitoMid + digitoDer;

        String msg = (num > -999 && num < 999) ? "Suma dígitos: " + sumaDigitos
                : "El número tiene que ser de 3 dígitos!";

        System.out.println(msg);
        sc.close();
    }
}