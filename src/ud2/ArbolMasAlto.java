package ud2;

import java.util.Scanner;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         ArbolMasAlto
 */
public class ArbolMasAlto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Altura árbol:");
        int alturaUsuario = sc.nextInt();
        System.out.println("==================");
        int alturaMax = 0;
        while (alturaUsuario >= 0) {
            if (alturaMax < alturaUsuario) {
                alturaMax = alturaUsuario;
            }
            System.out.println("Altura siguiente árbol(-1 o vacío para acabar):");
            alturaUsuario = sc.nextInt();
            System.out.println("======================");
        }
        System.out.println("Árbol más alto: " + alturaMax);

        sc.close();
    }
}
