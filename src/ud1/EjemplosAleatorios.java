package ud1;

import java.util.Random;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 *         EjemplosAleatorios
 */
public class EjemplosAleatorios {
    public static void main(String[] args) {
        final int NUM_ALUMNOS = 30;
        // Genera un número aleatorio con Math.random()
        System.out.println(Math.random());
        System.out.println(Math.random() * NUM_ALUMNOS);
        System.out.println(Math.floor(Math.random() * NUM_ALUMNOS));
        // Genera un número entero alaeatorio entre 1 y NUM_ALUMNOS
        int numAleatorio = (int) (Math.random() * NUM_ALUMNOS);
        System.out.println(numAleatorio);
        // Generando números aleatorios con la clase Random
        Random rnd = new Random();
        System.out.println(rnd.nextInt());
        System.out.println(rnd.nextInt(NUM_ALUMNOS + 1));
        System.out.println(rnd.nextInt(0, NUM_ALUMNOS + 1));
    }
}
