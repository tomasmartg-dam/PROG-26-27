package ud2;

import java.util.Random;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         NumerosAleatorios
 */
public class NumerosAleatorios {
    public static void main(String[] args) {
        final int NUM = 10;

        // Inicialización del contador
        int n = 1;
        while (n <= NUM) {
            System.out.println(n + ". " + Math.random());
            // Incrementar contador
            n++;
        }
    }
}
