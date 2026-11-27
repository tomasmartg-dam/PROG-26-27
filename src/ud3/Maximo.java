package ud3;

import java.util.Arrays;
import java.util.Random;

public class Maximo {
    public static void main(String[] args) {
        final int LONGITUD = 10;
        final int MAX_RANDOM = 100;
        Random rnd = new Random();

        int[] nums = new int[LONGITUD];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = rnd.nextInt(MAX_RANDOM) + 1;
        }

        System.out.println(Arrays.toString(nums));

        int maximo = Integer.MIN_VALUE;
        for (int numero : nums) {
            if (numero > maximo) {
                maximo = numero;
            }
        }
        System.out.println("Máximo: " + maximo);

        // Índice
        int maximoIndice = Integer.MIN_VALUE;
        int posicionMaximo = -1;

        for (int i = 0; i < nums.length; i++) {
            if (i==0||nums[i] > maximoIndice) {
                maximoIndice = nums[i];
                posicionMaximo = i;
            }
        }
        System.out.println("Máximo: " + maximoIndice + " en la posición " + posicionMaximo + " del Array ("
                + (posicionMaximo + 1) + "º número)");
    }
}
