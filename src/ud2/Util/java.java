package ud2.Util;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 *         java
 */
public class java {
    public static void esPar(int num) {
        if (num % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
        }
    }

    public static void esMayor(int num1, int num2) {
        int mayor = Math.max(num1, num2);
        System.out.println("El mayor es: " + mayor);
    }

    public static void esCasiCero(int n) {
        if (n > -1 && n < 1 && n != 1) {
            System.out.println(n + " es un número casi 0");
        } else {
            System.out.println(n + " no es un número casi-cero");
        }
    }

    public static boolean esBisiesto(int anho) {
        if ((anho % 400 == 0) || (anho % 100 != 0 && anho % 4 == 0)) {
            System.out.println(anho + " es bisiesto");
            return true;
        } else {
            System.out.println(anho + " no es bisiesto");
            return false;
        }
    }

    public static void numCifras(int n) {
        int num = Math.abs(n);
        int cifras = 0;
        if (num >= 0 && num <= 99999) {
            if (num == 0) {
                cifras = 1;
                System.out.println(n + " tiene " + cifras + " cifras");
            } else if (num % 10000 == 0 || num / 10000 >= 1) {
                cifras = 5;
                System.out.println(n + " tiene " + cifras + " cifras");
            } else if (num % 1000 == 0 || num / 1000 >= 1) {
                cifras = 4;
                System.out.println(n + " tiene " + cifras + " cifras");
            } else if (num % 100 == 0 || num / 100 >= 1) {
                cifras = 3;
                System.out.println(num + " tiene " + cifras + " cifras");
            } else if (num % 10 == 0 || num / 10 >= 1) {
                cifras = 2;
                System.out.println(n + " tiene " + cifras + " cifras");
            } else {
                cifras = 1;
                System.out.println(n + " tiene " + cifras + " cifras");
            }
        } else {
            System.out.println("Número no válido");
        }
    }

    public static void notaEnTexto(int nota) {
        switch (nota) {
            case 0, 1, 2, 3, 4:
                System.out.println("Tienes un insuficiente");
                break;
            case 5:
                System.out.println("Tienes un suficiente");
                break;
            case 6:
                System.out.println("Tienes un bien");
                break;
            case 7, 8:
                System.out.println("Tienes un notable");
                break;
            case 9, 10:
                System.out.println("Tienes un sobresaliente");
                break;
            default:
                System.out.println("Nota no válida");
                break;
        }
    }

    public static void diaSemana(int dia) {
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;

            default:
                System.out.println("Día no válido");
                break;
        }
    }

    public static void esFechaCorrecta(int dia, int mes, int anho) {
        int diaReal = switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> {
                yield 31;
            }
            case 2 -> {
                yield 28;
            }
            case 4, 6, 9, 11 -> {
                yield 30;
            }
            default -> {
                yield -1;
            }
        };
        if (mes <= 0 || mes > 12) {
            System.out.println("Mes imposible");
        } else if (dia > diaReal) {
            System.out.println("Día imposible");
        } else {
            System.out.printf("Fecha correcta: %02d:%02d:%04d ", dia, mes, anho);
            esBisiesto(anho);
        }
    }

    public static void esHoraCorrecta(int hora, int minuto, int segundo) {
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

    public static void imprimirTriangulorectangulo(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static boolean esCapicua(long n) {
        if (n < 0) {
            return false;
        }
        long num = n;
        long invertido = 0;

        while (n > 0) {
            long digito = n % 10;
            invertido = invertido * 10 + digito;
            n /= 10;
        }

        return num == invertido;
    }

    public static void tuDNI(int n) {
        if (n > 9999999 && n < 100000000) {
            int resto = n % 23;
            String letra = "TRWAGMYFPDXBNJZSQVHLCKE";
            letra = letra.substring(resto, resto + 1);
            System.out.println(n + "" + letra.toUpperCase());
        } else {
            System.out.println("DNI inválido");
        }
    }

    public static void numDivPrimos(int num) {
        int contDiv = 0;
        for (int i = 2; i <= num; i++) {
            if (ud2.Primo.esPrimo(i) == true) {
                if (num % i == 0) {
                    contDiv++;
                }
            }
        }
        System.out.println("El número " + num + " tiene " + contDiv + " divisores primos");

    }

    public static boolean esVocal(char vocal) {
        String vocales = "aeiouAEIOUáéíóúÁÉÍÓÚ";
        return vocales.indexOf(vocal) != -1;
    }

    public static void hacerTriangulo(int n) {
        for (int i = 1; i <= n; i++) {
            for (int espacio = 1; espacio <= n - i; espacio++) {
                System.out.print(" ");
            }
            for (int asterisco = 1; asterisco <= i; asterisco++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        System.out.println("===========");
    }

    public static long factorial(int n) {
        long factorial = 1;

        if (n == 0) {
            factorial = 1;
        } else {
            for (int i = 1; i <= n; i++) {
                factorial = factorial * i;
            }
        }

        return factorial;
    }

}