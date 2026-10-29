package ud1;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         SegundosAHoras
 */
public class SegundosAHoras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime los segundos:");
        int segundosTotales = sc.nextInt();
        int segundos = segundosTotales % 60;

        int minutos = (segundosTotales / 60) % 60;

        int horas = segundosTotales / 3600;

        System.out.println("Segundos totales: " + segundosTotales);
        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundos);

        System.out.printf("%02d:%02d:%02d", horas, minutos, segundos);

        sc.close();
    }
}