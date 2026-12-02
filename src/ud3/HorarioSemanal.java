package ud3;

import java.time.Duration;
import java.time.LocalTime;
import java.time.Period;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         HorarioSemanal
 */
public class HorarioSemanal {
    public static void informeHorarioSemanal(LocalTime[][] horario) {
        int diaMasProductivo;
        Duration diferenciaDia;
        int diaMasTarde;
        for (int i = 0; i < horario.length; i++) {
            for (int j = 0; j < horario.length; j++) {
                diferenciaDia = Duration.between(horario[0][i], horario[0][j]);
            }
        }
    }

    public static void main(String[] args) {
        LocalTime[][] horario = {
                {
                        LocalTime.of(9, 0),
                        LocalTime.of(8, 20),
                        LocalTime.of(9, 4),
                        LocalTime.of(9, 1),
                        LocalTime.of(9, 0)
                }, // Entrada
                {
                        LocalTime.of(17, 4),
                        LocalTime.of(17, 13),
                        LocalTime.of(17, 3),
                        LocalTime.of(17, 1),
                        LocalTime.of(16, 49)
                } // Salida
        };
    }
}
