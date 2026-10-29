package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         Supermercado
 */
public class Supermercado {
    public static void main(String[] args) {
        introducirImporte();
    }

    public static double introducirImporte() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduciras los datos de tu compra hasta que no tengas más (-1)");
        double precio=-1;
        int unidades;
        double importeTotal = 0;
        do {
            System.out.println("Introduzca el precio del producto: ");
            precio = sc.nextDouble();
            System.out.println("Ahora el número de unidades: ");
            unidades = sc.nextInt();
            importeTotal += (precio * unidades);
            System.out.println("Importe actual: " + importeTotal + " (+" + (precio * unidades) + ")");
        } while (precio != -1 || unidades != -1);

        sc.close();
        return importeTotal;
    }

    public static double calcularImporte() {
        return 1;
    }

    public static void controlarErrores() {
        try {
            introducirImporte();
        } catch (Exception e) {

        }
    }
}
