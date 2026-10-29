package ud2;

import java.util.Random;
import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 */
public class NumeroSecreto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        int numSecreto = rnd.nextInt(0, 101);
        System.out.println("Adivina: ");
        int numUsuario = sc.nextInt();
        int contIntentos = 0;
        while ((numSecreto != numUsuario) & (numUsuario != -1)) {
            contIntentos++;
            if (numSecreto > numUsuario) {
                System.out.println("Mayor");
            } else if (numSecreto < numUsuario) {
                System.out.println("Menor");
            }
            System.out.println("Fallaste, adivina de nuevo (-1 para rendirse): ");
            System.out.println("====================");
            numUsuario = sc.nextInt();
        }
        if (numUsuario == -1) {
            System.out.println("Te rendiste, el número secreto era: " + numSecreto);
            System.out.println("Hiciste " + contIntentos + " intentos hasta rendirte");
        } else {
            System.out.println("Acertaste, el número era: " + numSecreto);
            System.out.println("Hiciste " + contIntentos + " intentos hasta acertar");
        }
        sc.close();
    }
}
