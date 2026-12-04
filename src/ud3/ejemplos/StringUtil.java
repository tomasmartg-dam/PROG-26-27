package ud3.ejemplos;

public class StringUtil {
    static int contarEspacios(String cad) {
        int espacios = 0;
        for (int i = 0; i < cad.length(); i++) {
            if (Character.isSpaceChar(cad.charAt(i))) {
                espacios++;
            }
        }
        return espacios;
    }

    static String invertirCadena(String cad) {
        String cadFinal = "";
        for (int i = cad.length() - 1; i >= 0; i--) {
            cadFinal = cadFinal + cad.charAt(i);
        }
        return cadFinal;
    }

    static String sinVocales(String cad) {
        if (cad == null) {
            return null;
        }

        char[] letraCad = cad.toCharArray();

        StringBuilder cadFinal = new StringBuilder("");

        for (int i = 0; i < cad.length(); i++) {
            if (!esVocal(cad.charAt(i))) {
                cadFinal.insert(cadFinal.length(), cad);
            }
        }
        return String.valueOf(cadFinal);
    }

    static boolean esVocal(char letra) {
        String vocales = "aeiouáéíóú";
        return vocales.contains(String.valueOf(Character.toLowerCase(letra)));
    }

    public static void main(String[] args) {
        char cad = 'á';
        System.out.println(esVocal(cad));
    }

}
