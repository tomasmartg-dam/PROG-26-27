package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Potencia
 */
public class Potencia {
    public static double potenciaIterativa(double a, int n) {
        double r = 1;
        for (int i = 0; i < n; i++) {
            r *= a;
        }
        return r;
    }

    public static double potencia(double a, int n) {
        double resultado = 1;
        if (n < 0) {
            return resultado;
        } else {
            for (int i = 0; i < n; i++) {
                resultado *= a;
            }
        }
        return resultado;
    }

    public static void potenciaRecursiva(double a, double n) {
        double potencia = a * potenciaIterativa(a, (int) (n - 1));
        System.out.println(potencia);
    }

    public static void main(String[] args) {
        System.out.println(potencia(2, 2));
        potenciaRecursiva(2, 2);
        System.out.println(potenciaIterativa(2, 2));
    }
}
