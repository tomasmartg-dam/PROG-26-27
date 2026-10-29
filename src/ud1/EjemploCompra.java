package ud1;

/**
 * 
 * @author Tomás Martínez Gallo
 *         EjemploCompra
 */

// Crea un programa en java que defina dos variables que representen el precio
// de un producto y la cantidad de unidades compradas y que muestre por pantalla
// el importe total a pagar
public class EjemploCompra {
    public static void main(String[] args) {
        double precio = 2;
        int cantidad = 4;
        double costeTotal = precio * cantidad;
        System.out.println(costeTotal);
    }
}