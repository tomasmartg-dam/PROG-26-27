package ud2;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         Cilindro
 */
public class Cilindro {
    public static void areaVolumenCilindro(int altura, int radioBase) {
        if (altura <= 0 || radioBase <= 0) {
            System.out.println("Datos incorrectos");
        } else {
            double area = 2 * Math.PI * radioBase * (altura * radioBase);
            System.out.printf("Área: %.2f metros cuadrados \n", area);
            double volumen = Math.PI * Math.pow(radioBase, 2) * altura;
            System.out.printf("Volumen: %.2f metros cuadrados", volumen);
        }
    }

    public static void main(String[] args) {
        areaVolumenCilindro(2, 4);
    }
}
