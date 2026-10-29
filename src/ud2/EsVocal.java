package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         EsVocal
 */
public class EsVocal {
    public static boolean esVocal(char vocal) {
        String vocales = "aeiouAEIOUáéíóúÁÉÍÓÚ";
        return vocales.indexOf(vocal) != -1;
    }

    public static void main(String[] args) {
        System.out.println(esVocal('a'));
        System.out.println(esVocal('e'));
        System.out.println(esVocal('i'));
        System.out.println(esVocal('o'));
        System.out.println(esVocal('u'));
        System.out.println(esVocal('á'));
        System.out.println(esVocal('é'));
        System.out.println(esVocal('í'));
        System.out.println(esVocal('ó'));
        System.out.println(esVocal('ú'));
        System.out.println(esVocal('A'));
        System.out.println(esVocal('E'));
        System.out.println(esVocal('I'));
        System.out.println(esVocal('O'));
        System.out.println(esVocal('U'));
        System.out.println(esVocal('Á'));
        System.out.println(esVocal('É'));
        System.out.println(esVocal('Í'));
        System.out.println(esVocal('Ó'));
        System.out.println(esVocal('x'));
    }
}
