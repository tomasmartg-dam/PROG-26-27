package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 */
public class SumarImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número impar:");
        int impar = sc.nextInt();
        System.out.println("====================");
        int contSuma = 0;
        int suma = 0;
        while (contSuma < 10) {
            if (impar % 2 == 1) {
                contSuma++;
                suma += impar;
            }
            if (contSuma <= 9) {
                System.out.println("Suma actual: " + suma);
                System.out.println("====================");
                System.out.println("Número impar: ");
                impar = sc.nextInt();
                System.out.println("===================");
            }
        }
        System.out.println("Suma final: " + suma);

        sc.close();
    }
}
