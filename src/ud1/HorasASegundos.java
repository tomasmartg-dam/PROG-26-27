package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 *         HorasASegundos
 */
public class HorasASegundos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime las horas:");
        int horas = sc.nextInt();
        System.out.println("Dime los minutos");
        int minutos = sc.nextInt();
        System.out.println("Dime los segundos:");
        int segundos = sc.nextInt();
        int segundosTotales = ((horas * 3600) + (minutos * 60) + segundos);
        System.out.println(horas + " horas, " + minutos + " minutos y " + segundos + " segundos son en total: "
                + segundosTotales + " segundos");
        sc.close();
    }
    /*
     * public static void main(String[] args) {
     * Scanner sc = new Scanner(System.in);
     * System.out.println("Dime una cantidad grande de segundos");
     * final int SEGUNDOSOG = sc.nextInt();
     * int segundos = SEGUNDOSOG;
     * int minutos = 0;
     * int horas = 0;
     * int dias = 0;
     * while (segundos >= 60) {
     * segundos = segundos - 60;
     * minutos++;
     * while (minutos >= 60) {
     * minutos = minutos - 60;
     * horas++;
     * while (horas >= 24) {
     * horas = horas - 24;
     * dias++;
     * }
     * }
     * }
     * System.out
     * .println(
     * SEGUNDOSOG + " segundos son: " + dias + " dias, " + horas + " horas y " +
     * minutos + " minutos");
     * sc.close();
     * }
     */

}
