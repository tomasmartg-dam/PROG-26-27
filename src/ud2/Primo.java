package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Primo
 */
public class Primo {
    public static boolean esPrimo(int num) {
        for (int i = 2; i < num; i++) {
            if (num < 2) {
                return false;
            }
            if (num % i == 0) {
                return false;
            }

        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(esPrimo(3));
        System.out.println(esPrimo(4));
        System.out.println(esPrimo(7));
    }
}
