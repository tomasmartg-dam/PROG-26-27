package ud1.examen;

import java.util.Scanner;

/**
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         SalarioSemanal
 */
public class SalarioSemanal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double SALARIO_SEMANA = 12.5;
        System.out.println("Horas trabajadas: ");
        double horas = sc.nextDouble();
        String msg = horas > 40 ? "Salario total: " + (((horas - 40) * SALARIO_SEMANA * 2) + (40 * SALARIO_SEMANA))
                : "Salario total: " + (horas * SALARIO_SEMANA);
        System.out.println(msg);
        sc.close();
    }
}
