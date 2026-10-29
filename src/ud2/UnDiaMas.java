package ud2;

import java.time.LocalDate;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * UnDiaMas
 */

import java.util.Scanner;

public class UnDiaMas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Año: ");
        int anho = sc.nextInt();
        System.out.println("Mes: ");
        int mes = sc.nextInt();
        System.out.println("Día: ");
        int dia = sc.nextInt();
        int diaReal = switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> {
                yield 31;
            }
            case 2 -> {
                if (ud2.Util.java.esBisiesto(anho) == true) {
                    yield 29;
                }
                yield 28;
            }
            case 4, 6, 9, 11 -> {
                yield 30;
            }
            default -> {
                yield -1;
            }
        };
        if (mes < 1 || mes > 12) {
            System.out.println("Mes no válido");
        } else if (dia > diaReal || dia <= 0 || diaReal == -1) {
            System.out.println("Día incorrecto");
        } else {
            dia = dia + 1;
            if (dia > diaReal) {
                dia = 1;
                mes++;
                if (mes > 12) {
                    mes = 1;
                    anho++;
                }
            }
            System.out.printf("Fecha un día después -> %02d:%02d:%04d", dia, mes, anho);
        }

        sc.close();
    }

}
