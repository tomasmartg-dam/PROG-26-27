package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Entradas
 */
public class Entradas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double PRECIO_INFANTIL = 15.5;
        final double PRECIO_ADULTO = 20;

        System.out.println("¿Cuántas entradas INFANTILes van a querer?");
        int numInfantil = sc.nextInt();
        System.out.println("¿Cuántas entradas adultas van a querer?");
        int numAdulto = sc.nextInt();

        double precio = PRECIO_INFANTIL * numInfantil + PRECIO_ADULTO * numAdulto;
        double precioFinal = precio >= 100 ? precio * 0.95 : precio;
        System.out.printf("El total serán: %.2f euros", precioFinal);
        sc.close();
    }
}
