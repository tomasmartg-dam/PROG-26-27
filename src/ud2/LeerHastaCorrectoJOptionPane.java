package ud2;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class LeerHastaCorrectoJOptionPane {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        boolean lecturaCorrecta = false;
        do {
            try {
                String numStr = JOptionPane.showInputDialog("Número entero: ");
                n = Integer.parseInt(numStr);
                lecturaCorrecta = true;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ERROR: No es número entero");
            }
        } while (!lecturaCorrecta);

        JOptionPane.showMessageDialog(null, "Número correcto: " + n);

        sc.close();
    }
}
