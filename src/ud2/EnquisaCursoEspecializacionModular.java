package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         EnquisaCursoEspecializacion
 */

public class EnquisaCursoEspecializacionModular {
    public static void mostrarMenu() {
        System.out.println("Escoge curso:");
        System.out.println("==============================");
        System.out.println("1. Ciber");
        System.out.println("2. DV-VR");
        System.out.println("3. IA e BigData");
        System.out.println("4. Ningún curso");
        System.out.println("0. Saír");
    }

    public static int pedirOpcion() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escoge curso: ");
        return sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        mostrarMenu();

        int opcion = pedirOpcion();

        while (opcion != 0) {
            // Incrementar contador
            System.out.println("Respuesta registrada");

            mostrarMenu();

            opcion = pedirOpcion();
        }
        System.out.println("Gracias por las participaciones!!!");
        sc.close();
    }
}
