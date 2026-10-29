package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         NumDivisoresPrimos
 */
public class NumDivisoresPrimos {
    public static void numDivPrimos(int num) {
        int contDiv = 0;
        for (int i = 2; i <= num; i++) {
            if (ud2.Primo.esPrimo(i) == true) {
                if (num % i == 0) {
                    contDiv++;
                }
            }
        }
        System.out.println("El número " + num + " tiene " + contDiv + " divisores primos");

    }

    public static void main(String[] args) {
        numDivPrimos(65);
        numDivPrimos(60);
        numDivPrimos(5);
        numDivPrimos(2);
    }
}
