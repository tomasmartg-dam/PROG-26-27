package ud3;

import java.util.Arrays;
import java.util.Random;


public class ArraysUtil {
    static int[] arrayAleatorio(int n, int rndInicio, int rndFin) {
        int[] numeros = new int[n];
        Random rnd = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rnd.nextInt(rndFin - rndInicio + 1) + rndInicio;
        }

        return numeros;
    }

    static int suma(int[] n) {
        int suma = 0;
        for (int numero : n) {
            suma += numero;
        }
        return suma;
    }

    static void imprimirInverso(int[] n) {
        for (int i = n.length; i >= 0; i--) {
            System.out.print(n[i] + " ");
        }
    }

    static int maximo(int[] n) {
        int maximo = Integer.MIN_VALUE;
        for (int numero : n) {
            if (numero > maximo) {
                maximo = numero;
            }
        }
        return maximo;
    }

    static int[] insertarAlFinal(int[] t, int valor) {
        int[] tAux = new int[t.length + 1];
        for (int i = 0; i < t.length; i++)
            tAux[i] = t[i];
        tAux[tAux.length - 1] = valor;
        return tAux;
    }

    static int[] insertarAlInicio(int[] t, int valor) {
        int[] tAux = new int[t.length + 1];
        for (int i = 0; i < t.length; i++)
            tAux[i + 1] = t[i];
        tAux[0] = valor;
        return tAux;
    }

    static int[] invertirArray(int[] t) {
        int cont = -1;
        int[] tInversa = new int[t.length];
        for (int i = t.length - 1; i >= 0; i--) {
            cont++;
            tInversa[cont] = t[i];
        }
        return tInversa;
    }

    static int[] eliminarFinal(int[] t) {
        int[] tAux = new int[t.length - 1];
        for (int i = 0; i < t.length - 1; i++) {
            tAux[i] = t[i];
        }
        return tAux;
    }

    static int[] eliminarInicial(int[] t) {
        int[] tAux = new int[t.length - 1];
        for (int i = 0; i < tAux.length; i++) {
            tAux[i] = t[i + 1];
        }

        return tAux;
    }

    static int[] insertarEnPosicion(int[] t, int valor, int pos) {
        int[] tAux = new int[t.length + 1];
        if (pos < 0 || pos > t.length) {
            throw new IllegalArgumentException("Índice fuera de rango");
        }
        for (int i = 0; i < pos; i++) {
            tAux[i] = t[i];
        }

        for (int i = pos; i < t.length; i++) {
            tAux[i + 1] = t[i];
        }

        tAux[pos] = valor;

        return tAux;
    }

    static int[] eliminarEnPosicion(int[] t, int pos) {
        if (pos > t.length - 1 || pos < 0) {
            throw new IllegalArgumentException("Índice fuera de rango");
        }

        int[] tAux = new int[t.length - 1];
        for (int i = 0; i < pos; i++) {
            tAux[i] = t[i];
        }
        for (int i = pos; i < t.length - 1; i++) {
            tAux[i] = t[i + 1];
        }
        return tAux;
    }

    static int[] concatenar(int[] t1, int[] t2) {
        int[] tFinal = new int[t1.length + t2.length];
        for (int i = 0; i < t1.length; i++)
            tFinal[i] = t1[i];
        for (int j = t1.length; j < tFinal.length; j++) {
            tFinal[j] = t2[j - t1.length];
        }
        return tFinal;
    }

    static int[] ordernarArray(int[] t) {
        Arrays.sort(t);
        return t;
    }

    static int[] insertarOrdenado(int[] t, int valor) {
        ordernarArray(t);
        int[] tAux = new int[t.length + 1];
        for (int i = 0; i < t.length; i++)
            tAux[i + 1] = t[i];
        tAux[0] = valor;
        ordernarArray(tAux);
        return tAux;
    }

    public static void main(String[] args) {
        int[] t1 = { 1, 0, 2, 3, 45, 23, 5, 676, 45, 23, 54, 765, 0 };
        int[] t2 = { 4, 5 };
        int tNew[] = concatenar(t1, t2);
        tNew = insertarOrdenado(tNew, 3);
        System.out.println(Arrays.toString(tNew));
    }

}
