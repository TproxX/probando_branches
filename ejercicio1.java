package com.example;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        boolean isNumber = true;
        do {
            String entrada = JOptionPane.showInputDialog("ingrese el numero");
            try {
                int numero = Integer.parseInt(entrada);
                JOptionPane.showMessageDialog(null, "Es un número entero: " + numero);
                isNumber = false;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "el dato ingresado no es un número \n" + e.toString() + "\n"
                        + e.getMessage());
            }
        } while (isNumber);

    }
}