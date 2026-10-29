package ud1.examen;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Esfera
 */
public class Esfera {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Radio: ");
        int radio = sc.nextInt();
        double area = 4 * Math.PI * Math.pow(radio, 2);
        System.out.println("Área: " + area);
        double volumen = (4 / 3.) * Math.PI * Math.pow(radio, 3);
        System.out.println("Volumen: " + volumen);
        sc.close();
    }
}
