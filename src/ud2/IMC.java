package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 *         IMC
 */
public class IMC {
    public static double imc(double kg, double cm) {
        int clasificacion = 0;
        if ((kg >= 20 && kg <= 300) && (cm >= 50 && cm <= 250)) {
            double imc = kg / (Math.pow(cm, 2) / 100);
            if (imc >= 30) {
                clasificacion = 4;
            } else if (imc >= 25) {
                clasificacion = 3;
            } else if (imc >= 18.5 && imc <= 24.99) {
                clasificacion = 2;
            } else if (imc < 18.5) {
                clasificacion = 1;
            }
        }

        return clasificacion;
    }

    public static void main(String[] args) {
        int valor = (int) imc(130, 198);
        switch (valor) {
            case 1:
                System.out.println("Bajo peso");
                break;
            case 2:
                System.out.println("Normal");
                break;
            case 3:
                System.out.println("Sobrepeso");
                break;
            case 4:
                System.out.println("Obesidad");
                break;

            default:
                System.out.println("Datos inválidos");
                break;
        }
    }
}
