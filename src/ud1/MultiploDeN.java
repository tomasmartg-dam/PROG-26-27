package ud1;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         MultiploDeN
 */
public class MultiploDeN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un número: ");
        int num = sc.nextInt();
        System.out.println("Dime de que tiene que ser múltiplo: ");
        int multiplo = sc.nextInt();
        int diferenciaParaMultiplo = multiplo - (num % multiplo);
        String msg = diferenciaParaMultiplo == multiplo ? "El número es multiplo de " + multiplo
                : "El número no es múltiplo de " + multiplo + " , le falta sumarle: " + diferenciaParaMultiplo;
        System.out.println(msg);
        sc.close();
    }
}
