package ud3;

import java.util.Arrays;
import java.util.Random;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         OrdenInverso
 */
public class OrdenInverso {
    public static void main(String[] args) {
        final int LONGITUD = 10;
        final int MAX_RANDOM = 100;
        Random rnd = new Random();

        int[] t1 = new int[LONGITUD];

        for (int i = 0; i < t1.length; i++) {
            t1[i] = rnd.nextInt(MAX_RANDOM) + 1;
        }
        System.out.println(Arrays.toString(t1));
        int cont = -1;
        int[] t2 = new int[LONGITUD];
        for (int i = t1.length - 1; i >= 0; i--) {
            cont++;
            t2[cont] = t1[i];
        }
        System.out.println(Arrays.toString(t2));
    }
}
