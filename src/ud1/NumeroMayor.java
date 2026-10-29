package ud1;

import java.util.Random;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         NumeroMayor
 */
public class NumeroMayor {
    public static void main(String[] args) {
        Random rnd = new Random();

        final int INICIAL = 0;
        final int FINAL = 68;
        int rnd1 = rnd.nextInt(INICIAL, FINAL);
        int rnd2 = rnd.nextInt(INICIAL, FINAL);

        System.out.println(rnd1);
        System.out.println(rnd2);
        System.out.println(rnd1 > rnd2 ? "El primero es mayor" : rnd2 == rnd1 ? "Son iguales" : "El segundo es mayor");

        int random1 = (int) (Math.random() * FINAL);
        int random2 = (int) (Math.random() * FINAL);
        int random3 = (int) (Math.random() * FINAL);
        int random4 = (int) (Math.random() * FINAL);
        int mayor34 = Math.max(random3, random4);
        int mayor12 = Math.max(random1, random2);
        int mayor = Math.max(mayor34, mayor12);

        System.out.println("Primero: " + random1);
        System.out.println("Segundo: " + random2);
        System.out.println("Tercero: " + random3);
        System.out.println("Cuarto: " + random4);

        System.out.println("El mayor de los cuatro es: " + mayor);

    }
}
