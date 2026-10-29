package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         E0213
 */
public class UnSegundoMas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame la hora: ");
        int hora = sc.nextInt();
        System.out.println("Dame los minutos: ");
        int minutos = sc.nextInt();
        System.out.println("Dame los segundos: ");
        int segundos = sc.nextInt();
        int segundosMasUno = segundos + 1;

        if (hora > 24 || hora < 0 || segundos < 0 || minutos < 0
                || segundosMasUno < 0) {
            System.out.println("No válido");
        } else {
            if (segundos >= 60) {
                minutos += segundos / 60;
                segundos = segundos % 60;
            }
            if (minutos >= 60) {
                hora += minutos / 60;
                minutos = minutos % 60;
            }
            if (hora >= 24) {
                hora = hora % 24;
            }
            System.out.println("Hora -> " + hora);
            System.out.println("Minuto -> " + minutos);
            System.out.println("Segundos -> " + segundos);
            System.out.printf("Hora actual -> %02d:%02d:%02d", hora, minutos, segundos);

            if (segundosMasUno < 60) {
                System.out.println();
                System.out.printf("Hora (+1 seg.) -> %02d:%02d:%02d", hora, minutos, segundosMasUno);
            }
            if (segundosMasUno >= 60) {
                minutos += segundosMasUno / 60;
                segundosMasUno = segundosMasUno % 60;
                if (minutos >= 60) {
                    hora += minutos / 60;
                    minutos = minutos % 60;
                }
                if (hora >= 24) {
                    hora = hora % 24;
                }
                System.out.println("Hora -> " + hora);
                System.out.println("Minuto -> " + minutos);
                System.out.println("Segundos -> " + segundosMasUno);
                System.out.printf("Hora (+1 seg.) -> %02d:%02d:%02d", hora, minutos, segundosMasUno);
            }
        }
        sc.close();
    }
}