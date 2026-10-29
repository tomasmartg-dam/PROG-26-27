package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 */
public class FechaCorrecta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿En qué año estamos?");
        int anho = sc.nextInt();
        System.out.println("¿En qué mes estamos?");
        int mes = sc.nextInt();
        System.out.println("¿Qué día es hoy?");
        int dia = sc.nextInt();
        int diaReal = switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> {
                yield 31;
            }
            case 2 -> {
                yield 28;
            }
            case 4, 6, 9, 11 -> {
                yield 30;
            }
            default -> {
                yield -1;
            }
        };
        if (mes <= 0 || mes > 12) {
            System.out.println("Mes imposible");
        } else if (dia > diaReal) {
            System.out.println("Día imposible");
        } else {
            System.out.printf("Fecha correcta: %02d:%02d:%04d ", dia, mes, anho);
        }
        sc.close();
    }
}
