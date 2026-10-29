package ud1;

//import java.util.Random;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 */

// Random rnd = new Random();rnd.nextInt(0,100);System.out.println(rnd);

public class conversionTipos {
    public static void main(String[] args) {
        // EJ1 ¿Qué valor tiene b? --> 10.0
        int a = 10;
        double b = a;
        System.out.println("EJ1 --> " + b);

        // EJ2 ¿Qué valor tiene la variable y después de hacer el casting? ¿Por qué? -->
        // 9, porque double usa decimales mientras que int es entero por lo que al hacer
        // casting elimina la parte decimal
        double x = 9.99;
        int y = (int) x;
        System.out.println("EJ2 --> " + y);

        // EJ3 Explica cómo y por qué ocurre la conversión implícita en cada línea.
        // ¿Alguno de los tipos de datos puede perder precisión durante estas
        // conversiones?

        short s = 5;
        int i = s; // Pasa de numeros pequeños a uno entero
        long l = i; // Pasa de numeros enteros a numeros entero largo
        float f = l; // Pasa de numeros enteros largos a numero real de precisión simple
        double d = f; // Pasa de numeros reales de precisión simple a numero real de precisión doble
        System.out.println("EJ3 --> " + d);

        // EJ4 ¿Cuál es el valor de resultado y por qué no muestra los decimales?

        int a2 = 5;
        int b2 = 2;
        double resultado = a2 / b2;
        System.out.println("EJ4 --> " + resultado);

        // EJ5 ¿Qué valor tiene letra después del casting? ¿Qué relación tiene con el
        // valor numérico? Cambia el valor de num y observa qué caracteres se generan
        // tras el casting. Prueba con números entre 65 y 90, y luego entre 97 y 122.

        int num = 65;
        char letra = (char) num;
        System.out.println("EJ5 --> " + letra);

        // EJ6 1. Explica cómo ocurre la conversión implícita entre int y double en la
        // operación de suma. ¿Por qué no se necesita un casting explícito? 2. Modifica
        // el código para almacenar el resultado en una variable de tipo int. ¿Cuál es
        // el resultado? 3. Añade a la expresión un casting a tipo int y explica qué
        // sucede con el valor de resultado.

        int x2 = 100;
        double y2 = 20.5;
        double resultado2 = x2 + y2;
        System.out.println("EJ6 --> " + resultado2);

        // EJ7 ¿Qué valor tiene pequeño después del casting? ¿Por qué hay una pérdida de
        // información?

        long grande = 9876543210L;
        int pequeño = (int) grande;
        System.out.println("EJ7 --> " + pequeño);

        // EJ8 ¿Cuál es el valor de ascii y por qué? ¿Cómo afecta el casting de char a
        // int? Modifica el valor de c y convierte varios caracteres a sus valores ASCII
        // correspondientes. Luego, realiza la operación inversa, convirtiendo números a
        // caracteres.

        char c = 'A';
        int ascii = (int) c;
        System.out.println("EJ8 --> " + ascii);

        // EJ9 1. ¿Por qué es posible sumar un byte con un int sin necesidad de casting?
        // ¿Qué tipo de conversión implícita ocurre? 2. Intenta almacenar el resultado
        // de b + 10 en una variable de tipo byte sin usar casting explícito y explica
        // el error que ocurre. 3. Añade el casting correcto para hacer que funcione.

        byte b3 = 120;
        int resultado3 = b3 + 10;
        System.out.println("EJ9 --> " + resultado3);

        // EJ10 1. Explica cómo se realiza la conversión de una cadena de texto a un
        // número entero. 2. Intenta convertir un String a un tipo double utilizando un
        // método similar. 3. Amplía: ¿cómo se podría manejar una posible excepción si
        // la cadena no contiene un número válido?

        String numeroEnTexto = "100";
        int numero = Integer.parseInt(numeroEnTexto);
        System.out.println("EJ10 --> " + numero);

    }
}