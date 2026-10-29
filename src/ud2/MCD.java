package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         MCD
 */
public class MCD {
    public static int mcd(int a, int b) {
        if (a == 0) {
            return b;
        }
        if (b == 0) {
            return a;
        }
        if (a >= b) {
            return mcd(a - b, b);
        }
        return mcd(a, b - a);
    }

    public static void main(String[] args) {
        System.out.println(mcd(28, 12));
    }
}
