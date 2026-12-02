package ud3;

public class MatrizMagica {
    public static boolean esMagica(int[][] matriz) {
        if (matriz == null || matriz.length == 0) {
            return false;
        }
        int filas = matriz.length;

        for (int i = 0; i < filas; i++) {
            if (matriz[i] == null || matriz[i].length != filas) {
                return false;
            }
        }

        int sumaReferencia = 0;
        for (int i = 0; i < filas; i++) {
            sumaReferencia += matriz[0][i];
        }

        for (int i = 0; i < filas; i++) {
            int sumaFila = 0;
            int sumaColumna = 0;
            for (int j = 0; j < filas; j++) {
                sumaFila += matriz[i][j];
                sumaColumna += matriz[j][i];
            }
            if (sumaFila != sumaReferencia || sumaColumna != sumaReferencia) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        
    }
}
