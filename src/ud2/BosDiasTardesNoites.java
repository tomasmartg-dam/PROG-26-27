package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         BosDiasTardesNoites
 */
public class BosDiasTardesNoites {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Qué hora es exactamente?");
        int hora = sc.nextInt();
        if (hora > 24 || hora < 0) {
            System.out.println("Hora no válida");
        } else if ((hora >= 21 && hora <= 24) || (hora >= 0 && hora <= 6)) {
            System.out.println("Boas noites");
        } else if (hora >= 7 && hora <= 13) {
            System.out.println("Bos días");
        } else if (hora >= 14 && hora <= 20) {
            System.out.println("Boas tardes");
        }
        sc.close();
    }
}
