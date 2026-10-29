package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Triangulo
 */
public class Triangulo {
    public static void hacerTriangulo(int n) {
        for (int i = 1; i <= n; i++) {
            for (int espacio = 1; espacio <= n - i; espacio++) {
                System.out.print(" ");
            }
            for (int asterisco = 1; asterisco <= i; asterisco++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        System.out.println("===========");
    }

    public static void main(String[] args) {
        hacerTriangulo(3);
        hacerTriangulo(2);
        hacerTriangulo(5);
    }
}
