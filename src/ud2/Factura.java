package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Factura
 */
public class Factura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Precio: ");
        double precioProducto = sc.nextDouble();
        System.out.println("Unidades: ");
        int unidades = sc.nextInt();
        final double IVA = 0.21;

        double precioTotal = (precioProducto * unidades) * (1 + IVA);

        if (precioTotal >= 100) {
            precioTotal = precioTotal * .95;
        }
        System.out.printf("Precio final: %.2f euros", precioTotal);
        sc.close();
    }
}
