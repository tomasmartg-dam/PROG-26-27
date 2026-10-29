package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         CuentaAtrasrecursiva
 */
public class CuentaAtrasrecursiva {
    public static void cuentaAtrasrecursiva(int n) {
        System.out.println(n);
        if (n > 0) {
            cuentaAtrasrecursiva(n - 1);
        }
    }

    public static void main(String[] args) {
        cuentaAtrasrecursiva(5);
    }
}
