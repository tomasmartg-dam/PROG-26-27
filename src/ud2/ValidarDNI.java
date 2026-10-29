package ud2;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         ValidarDNI
 */
public class ValidarDNI {
    public static void tuDNI(int n) {
        if (n > 9999999 && n < 100000000) {
            int resto = n % 23;
            String letra = "TRWAGMYFPDXBNJZSQVHLCKE";
            letra = letra.substring(resto, resto + 1);
            System.out.println(n + "" + letra.toUpperCase());
        } else {
            System.out.println("DNI inválido");
        }
    }

    public static void main(String[] args) {
        tuDNI(12345678);
        tuDNI(99999999);
        tuDNI(78143002);
    }
}
