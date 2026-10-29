package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Rango
 */
public class Rango {
    public static void decirRango(int num1, int num2) {
        Scanner sc = new Scanner(System.in);
        int numMayor = 0;
        int numPequenho = 0;

        if (num1 > num2) {
            numMayor = num1;
            numPequenho = num2;
        } else if (num1 < num2) {
            numMayor = num2;
            numPequenho = num1;
        }

        if (num1 == num2) {
            System.out.println("Valen lo mismo los números por lo que no hay ningún entero entre ellos");
        } else {
            for (int i = numMayor; i >= numPequenho; i--) {
                System.out.println(numMayor + " ");
                numMayor--;
            }
        }
        System.out.println("==================");

        sc.close();
    }

    public static void main(String[] args) {
        decirRango(10, 20);
        decirRango(0, 5);
        decirRango(-1, 1);
    }
}
