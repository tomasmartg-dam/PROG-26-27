package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         E0210_Nota
 */
public class E0210_Nota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Qué nota sacaste?");
        int nota = sc.nextInt();

        switch (nota) {
            case 0, 1, 2, 3, 4:
                System.out.println("Tienes un insuficiente");
                break;
            case 5:
                System.out.println("Tienes un suficiente");
                break;
            case 6:
                System.out.println("Tienes un bien");
                break;
            case 7, 8:
                System.out.println("Tienes un notable");
                break;
            case 9, 10:
                System.out.println("Tienes un sobresaliente");
                break;
            default:
                System.out.println("Nota no válida");
                break;
        }

        sc.close();
    }
}
