package ud1;

import javax.swing.JOptionPane;

public class EjemploOptionPane {
    public static void main(String[] args) {
        String nombre = "";
        nombre = JOptionPane.showInputDialog("Escribe tu nombre");
        String msg = "Hola " + nombre + "!";
        JOptionPane.showMessageDialog(null, msg);

        String entradaUsusario = JOptionPane.showInputDialog("Escribe un número");
        int num = Integer.parseInt(entradaUsusario);
        double cuadrado = Math.pow(num, 2);
        msg = "El cuadrado del número es igual a: " + cuadrado;
        JOptionPane.showMessageDialog(null, msg);
    }
}
