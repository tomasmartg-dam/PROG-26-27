package ud3;

import static org.junit.jupiter.api.Assertions.fail;

import java.util.Arrays;
import java.util.Random;

/**
 * 
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Matrices
 */
public class Matrices {
    public static void main(String[] args) {
        int datos[][];
        datos = new int[5][5];

        datos[3][3] = -2;

        datos = matrizCruz(9, 9);
        imprimir(datos);
        System.out.println("Datos: " + datos);
        System.out.println("Arrays.toString(datos): " + Arrays.toString(datos));
        System.out.println("Arrays.deepToString(datos): " + Arrays.deepToString(datos));

    }

    private static void imprimir(int[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                System.out.printf("%4d", datos[i][j]);
            }
            System.out.println();
        }
    }

    private static int[][] matrizAleatoria(int numFilas, int numCols) {
        Random rnd = new Random();
        int t[][] = new int[numFilas][numCols];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = rnd.nextInt(10) + 1;
            }
        }
        return t;
    }

    private static int[][] matrizCruz(int numFilas, int numCols) {
        Random rnd = new Random();
        int t[][] = new int[numFilas][numCols];
            for (int i = 0; i < t.length; i++) {
                for (int j = 0; j < t[i].length; j++) {
                    if ((i == j) || (j + i == t.length - 1)) {
                        t[i][j] = rnd.nextInt(1) + 1;
                    }
                }
            }
        
        return t;
    }
}
