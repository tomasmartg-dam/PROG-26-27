package ud1;

import java.util.Locale;
import java.util.Scanner;
import java.time.*;
import java.time.format.DateTimeFormatter;;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         EjemploCompra3
 */

public class EjemploCompra3 {
    public static void main(String[] args) {

        LocalTime hora = LocalTime.now();
        LocalDate fecha = LocalDate.now();
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd-MM-YYYY");

        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ITALY);

        final double IVA = 0.21;
        double precio;
        System.out.println("¿Cuánto vale el producto?");
        precio = sc.nextDouble();
        double cantidad;
        System.out.println("Cuánta cantidad de producto quieres?");
        cantidad = sc.nextDouble();
        double costeSinIVA = precio * cantidad;

        System.out.printf("Coste sin IVA: %.2f euros %n", costeSinIVA);

        double costeConIVA = costeSinIVA + costeSinIVA * IVA;

        System.out.printf("Coste con IVA (21%%): %.2f euros %n", costeConIVA);
        System.out.printf("Se ha efectuado la compra a las %s a día %s ", hora.format(formatoHora),
                fecha.format(formatoFecha));

        sc.close();
    }
}
