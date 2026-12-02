package ud3;

import java.util.Arrays;
import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         CamaraSecreta
 */
public class CamaraSecreta {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int codigoUser;
        int intentos = 0;
        final int TAMANHO = 5;
        final int INTENTOS_MAX = 5;

        int[] codigo = ud3.ArraysUtil.arrayAleatorio(TAMANHO, 0, 5);
        int[] codigoUserArray = new int[codigo.length];
        boolean acierto = Arrays.equals(codigoUserArray, codigo);
        System.out.println("El codigo tiene " + TAMANHO + " dígitos de 0 a 5");
        System.out.println("Introduce " + TAMANHO + " números con 1 espacio entre cada uno");
        do {
            for (int i = 0; i < codigo.length; i++) {
                codigoUser = sc.nextInt();
                codigoUserArray[i] = codigoUser;
                if (codigo[i] > codigoUser) {
                    System.out.println("El número es mayor que " + codigoUser + " en la posición " + i + " del Array");
                } else if (codigo[i] < codigoUser) {
                    System.out.println("El número es menor que " + codigoUser + " en la posición " + i + " del Array");
                } else if (codigo[i] == codigoUser) {
                    System.out.println("El número es igual que " + codigoUser + " en la posición " + i + " del Array");
                }
            }
            System.out.println("Tu código: " + Arrays.toString(codigoUserArray));
            intentos++;
        } while (intentos < INTENTOS_MAX || acierto == true);

        sc.close();
    }
}
