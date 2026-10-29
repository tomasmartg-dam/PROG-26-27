package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Calculadora
 */
public class Calculadora {
    public static void calculadora(int operando1, int operando2, int operacion) {
        switch (operacion) {
            case 1:
                int suma = operando1 + operando2;
                System.out.println("Suma de " + operando1 + " + " + operando2 + " = " + suma);
                break;
            case 2:
                int resta = operando1 - operando2;
                System.out.println("Resta de " + operando1 + " - " + operando2 + " = " + resta);
                break;
            case 3:
                int multiplicacion = operando1 * operando2;
                System.out.println("Multiplicación de " + operando1 + " * " + operando2 + " = " + multiplicacion);
                break;
            case 4:
                if (operando2 != 0) {
                    int divison = operando1 / operando2;
                    System.out.println("División de " + operando1 + " / " + operando2 + " = " + divison);
                } else {
                    System.out.println("Operador inválido");
                }
                break;

            default:
                System.out.println("Operación inválida");
                break;
        }
    }

    public static void main(String[] args) {
        calculadora(2, 2, 1);
        calculadora(2, 3, 2);
        calculadora(2, 2, 3);
        calculadora(2, 2, 4);
        calculadora(2, 0, 4);
        calculadora(2, -1, 4);
    }
}
