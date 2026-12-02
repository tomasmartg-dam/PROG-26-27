package ud3;

public class MontanhaRusa {
    public static int contarPicos(int[] alturas) {
        int picos = 0;
        for (int i = 0; i < alturas.length; i++) {
            int alturaAnterior = 0;
            int alturaSiguiente = 0;
            if (i == alturas.length) {
                alturaSiguiente = alturas[0];
            } else {
                alturaSiguiente = alturas[i + 1];
            }
            if (i == 0) {
                alturaAnterior = alturas[alturas.length - 1];
            } else {
                alturaAnterior = alturas[i - 1];
            }

            if (alturas[i] > alturaAnterior && alturas[i] > alturaSiguiente) {
                picos++;
                System.out.println("Hay un pico en la posición: " + i);
            }
        }
        return picos;
    }
}
