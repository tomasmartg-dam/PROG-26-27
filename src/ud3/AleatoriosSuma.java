package ud3;

import java.util.Arrays;
import java.util.Random;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         AleatoriosSuma
 */
public class AleatoriosSuma {
    public static void main(String[] args) {
        final int LONGITUD = 10;
        final int MAX_RANDOM = 100;
        Random rnd = new Random();

        int[] nums = new int[LONGITUD];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = rnd.nextInt(MAX_RANDOM) + 1;
            System.out.println(nums[i]);
        }

        System.out.println(Arrays.toString(nums));

        int suma = 0;
        for (int numero : nums) {
            suma += numero;
        }
        System.out.println(suma);

    }
}
