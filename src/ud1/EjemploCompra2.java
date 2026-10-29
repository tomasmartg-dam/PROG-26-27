package ud1;

/**
 * 
 * @author Tomás Martínez Gallo
 *         EjemploCompra
 */

public class EjemploCompra2 {
    public static void main(String[] args) {
        final double IVA = 0.21;
        double precio = 2;
        int cantidad = 4;
        double costeSinIVA = precio * cantidad;
        double costeConIVA = costeSinIVA + costeSinIVA * IVA;
        System.out.println("Coste sin IVA: " + costeSinIVA + "€");
        System.out.println("Coste con IVA (21%): " + costeConIVA + "€");
    }
}