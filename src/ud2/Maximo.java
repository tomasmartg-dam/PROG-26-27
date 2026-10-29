package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Maximo
 */
public class Maximo {
    public static void esMaximoEntreDos(int num1, int num2) {
        if (num1 > num2) {
            System.out.println("El primero es mayor");
        } else if (num2 > num1) {
            System.out.println("El segundo es mayor");
        }

        int mayor = Math.max(num1, num2);
        System.out.println("Mayor: " + mayor);
    }

    public static void esMaximoEntreTres(int num1, int num2, int num3) {
        int mayor = 0;
        if (num1 > num2 && num1 > num3) {
            System.out.println("El primero es mayor");
            mayor = num1;
        } else if (num2 > num1 && num2 > num3) {
            mayor = num2;
            System.out.println("El segundo es mayor");
        } else if (num3 > num1 && num3 > num2) {
            mayor = num3;
            System.out.println("El tercero es mayor");
        }

        System.out.println("Mayor: " + mayor);
    }

    public static void esMaximoEntreCuatro(int num1, int num2, int num3, int num4) {
        int mayor = 0;
        if (num1 > num2 && num1 > num3 && num1 > num4) {
            System.out.println("El primero es mayor");
            mayor = num1;
        } else if (num2 > num1 && num2 > num3 && num2 > num4) {
            mayor = num2;
            System.out.println("El segundo es mayor");
        } else if (num3 > num1 && num3 > num2 && num3 > num4) {
            mayor = num3;
            System.out.println("El tercero es mayor");
        } else if (num4 > num1 && num4 > num2 && num4 > num3) {
            mayor = num4;
            System.out.println("El cuarto es mayor");
        }

        System.out.println("Mayor: " + mayor);
    }

    public static void main(String[] args) {
        esMaximoEntreDos(2, 4);
        esMaximoEntreTres(1, 2, 3);
        esMaximoEntreCuatro(67, 2, 3, 4);
    }
}
