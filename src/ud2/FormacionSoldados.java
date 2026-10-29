package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         FormacionSoldados
 */
public class FormacionSoldados {
    public static void soldadosEnFormacion(int n) {
        while (n > 0) {
            int form;
            if (n <= 3) {
                form = n;
                System.out.printf("Formación en línea: %d soldados \n", form);
                for (int i = 0; i < form; i++) {
                    System.out.print("* ");
                }
            } else {
                form = (int) Math.sqrt(n);
                System.out.printf("Formación cuadrada: %d soldados \n", form * form);
                for (int i = 0; i < form; i++) {
                    for (int j = 0; j < form; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
            }
            n -= Math.pow(form, 2);
        }
    }
    public static void main(String[] args) {
        soldadosEnFormacion(16);
    }
}
