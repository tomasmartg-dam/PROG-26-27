package ud2;

import java.util.Random;

public class CalculadoraHumana {
    public static int generarOperacion(int operando) {
        Random rnd = new Random();
        int operador;
        int resultado = -1;
        int operando1 = generarRandom();
        int operando2 = generarRandom();
        boolean validar = true;
        if (resultado > 200 || resultado < 0) {
            validar = false;
        } else {
            validar = true;
        }
        do {
            operador = rnd.nextInt(0, 5);

            switch (operador) {
                case 1:
                    resultado = (operando1 + operando2);
                    System.out.println(operando1 + "+" + operando2 + " = " + resultado);
                    break;
                case 2:
                    resultado = (operando1 - operando2);
                    System.out.println(operando1 + "-" + operando2 + " = " + resultado);
                    break;

                case 3:
                    resultado = (operando1 * operando2);
                    System.out.println(operando1 + "*" + operando2 + " = " + resultado);
                    break;

                case 4:
                    resultado = (operando1 / operando2);
                    System.out.println(operando1 + "/" + operando2 + " = " + resultado);
                    break;

                default:
                    System.out.println("Esto no debería salirte");
                    break;
            }

            return resultado;
        } while (validar == false);
    }

    public static int generarRandom() {
        Random rnd = new Random();
        int n;
        return n = rnd.nextInt(0, 101);
    }

}
