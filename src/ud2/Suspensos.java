package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Suspensos
 */
public class Suspensos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nota (-1 para acabar recuento): ");
        int nota = sc.nextInt();
        System.out.println("==================");
        int contSuspensos = 0;
        while (nota >= 0 && nota <= 10) {
            if (nota < 5) {
                contSuspensos++;
            }
            System.out.println("Nota (-1 para acabar recuento): ");
            nota = sc.nextInt();
            System.out.println("==================");
        }
        System.out.println("Número de suspensos: " + contSuspensos);
        sc.close();
    }
}
