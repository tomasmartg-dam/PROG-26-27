package ud1;

import java.util.Scanner;

/**
 * 
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Par
 */

public class Par {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un número:");
        int num = sc.nextInt();
        boolean par = false;
        if (num % 2 == 0) {
            par = true;
            System.out.println(par);
        } else {
            par = false;
            System.out.println(par);
        }
        sc.close();
    }
}
