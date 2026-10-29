package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         EstadisticaNotas
 */
public class EstadisticaNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nota: ");
        int nota = sc.nextInt();
        System.out.println("=========================");
        int contAprobado = 0;
        int contSuspenso = 0;
        int contCondicionado = 0;
        while (nota >= 0 && nota <= 10) {
            if (nota >= 5) {
                contAprobado++;
            } else if (nota < 5) {
                contSuspenso++;
                if (nota == 4) {
                    contCondicionado++;
                }
            }
            System.out.println("Nota: ");
            nota = sc.nextInt();
            System.out.println("=========================");
        }
        System.out.println("Número aprobados: " + contAprobado);
        System.out.println("Número suspensos: " + contSuspenso);
        System.out.println("Número condicionados(dentro de los suspendidos): " + contCondicionado);
        sc.close();
    }
}
