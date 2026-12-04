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
        int totalSegundosTrabajados = 0;
        int maxSegundosTrabajadas = -1;
        LocalTime horaSalidaMasTarde = LocalTime.of(0, 0, 0);
        int diaMasTrabajado = -1;
        int diaSalidaMasTarde = -1;
        String dia = " ";

        for (int i = 0; i < horario[0].length; i++) {
            LocalTime horaEntrada = horario[0][i];
            LocalTime horaSalida = horario[1][i];
            Duration duracion = Duration.between(horaEntrada, horaSalida);

            long segundosTrabajados = duracion.getSeconds();
            totalSegundosTrabajados += segundosTrabajados;
            if (segundosTrabajados > maxSegundosTrabajadas) {
                maxSegundosTrabajadas = (int) segundosTrabajados;
                diaMasTrabajado = i;
            }

            if (horaSalida.isAfter(horaSalidaMasTarde) || horaSalida.equals(horaSalidaMasTarde)) {
                horaSalidaMasTarde = horaSalida;
                diaSalidaMasTarde = i;
            }

            System.out.println("Segundos trabajados día " + i + "( " + dia + " )" + ": " + duracion);
            switch (i) {
                case 0:
                    dia = "Lunes";
                    break;
                case 1:
                    dia = "Martes";
                    break;
                case 2:
                    dia = "Miércoles";
                    break;
                case 3:
                    dia = "Jueves";
                    break;
                case 4:
                    dia = "Viernes";
                    break;

                default:
                    break;
            }
        }
        System.out.println("Total de segundos trabajados esta semana: " + totalSegundosTrabajados);
        System.out.println(
                "Día que más ha trabajado: " + dia + " ( " + maxSegundosTrabajadas + " segundos )");
        System.out.println("Día que ha salido más tarde: " + dia + " ( " + horaSalidaMasTarde + " )");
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
        informeHorarioSemanal(horario);
    }
}
