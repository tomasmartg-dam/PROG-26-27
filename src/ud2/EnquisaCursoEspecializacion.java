package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         EnquisaCursoEspecializacion
 */
public class EnquisaCursoEspecializacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Mostrar menú
        System.out.println("Escoge curso:");
        System.out.println("==============================");
        System.out.println("1. Ciber");
        System.out.println("2. DV-VR");
        System.out.println("3. IA e BigData");
        System.out.println("4. Ningún curso");
        System.out.println("0. Saír");

        int opcion = sc.nextInt();

        while (opcion != 0) {
            // Incrementar contador
            System.out.println("Respuesta registrada");

            // Mostrar menú
            System.out.println("Escoge curso:");
            System.out.println("==============================");
            System.out.println("1. Ciber");
            System.out.println("2. DV-VR");
            System.out.println("3. IA e BigData");
            System.out.println("4. Ningún curso");
            System.out.println("0. Saír");

            opcion = sc.nextInt();
        }

        sc.close();
    }
}
