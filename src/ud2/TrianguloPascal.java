package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         TrianguloPascal
 */
public class TrianguloPascal {
    public static void hacerTrianguloPascal(int numFilas) {
        for (int n = 0; n < numFilas; n++) {
            for (int m = 0; m <= n; m++) {
                long mFacto = (int) factorialPascal(m) * (int) factorialPascal(numFilas - m);
                int num = (int) factorialPascal(numFilas) / (int) mFacto;
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    private static long factorialPascal(long n) {
        long resultado = ud2.Util.java.factorial((int) n);
        return resultado;
    }

    public static void main(String[] args) {
        hacerTrianguloPascal(5);
    }

}
