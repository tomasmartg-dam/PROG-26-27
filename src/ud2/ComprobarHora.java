package ud2;

public class ComprobarHora {
    static void compruebaHora(int hora, int minuto, int segundo) {
        if (hora > 24 || hora < 0) {
            System.out.println("Hora incorrecta: " + hora);
        } else {
            System.out.println("Hora correcta: " + hora);
        }
        if (minuto > 60 || minuto < 0) {
            System.out.println("Minuto incorrecto: " + minuto);
        } else {
            System.out.println("Minuto correcto: " + minuto);
        }
        if (segundo > 60 || segundo < 0) {
            System.out.println("Segundo incorrecto: " + segundo);
        } else {
            System.out.println("Segundo correcto: " + segundo);
        }
        System.out.println("===================================");
    }

    public static void main(String[] args) {
        compruebaHora(67, 2, 1);
        compruebaHora(-1, 2, 1);
        compruebaHora(0, 2, 1);
        compruebaHora(2, 2, 1);
    }
}
