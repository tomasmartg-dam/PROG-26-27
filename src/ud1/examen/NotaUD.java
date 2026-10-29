package ud1.examen;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         NotaUD
 */
public class NotaUD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nota teoría: ");
        double notaTeoria = sc.nextDouble();
        System.out.println("Nota práctica: ");
        double notaPractica = sc.nextDouble();
        System.out.println("Nota aula (-1 si no tenía que hacerlo): ");
        double notaAula = sc.nextDouble();

        double notaPreaAula = notaTeoria * .4 + notaPractica * .6;

        double notaFinal = (notaPractica < 5 || notaTeoria < 5) ? Math.min(4, notaPreaAula)
                : notaAula == -1 ? (notaPreaAula) : (notaTeoria * .4 + notaPractica * .6 + notaAula * .2) / 1.2;
        // A partir de 15 decimales (el decimal 16-->) cuenta el el 4,99.. como un 5

        System.out.printf("Nota final: %.2f", notaFinal);

        sc.close();
    }
}
