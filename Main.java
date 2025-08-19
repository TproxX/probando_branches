package com.example.jercicio2;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String lista[] = { "1", "1", "4", "32" };
        JOptionPane.showMessageDialog(null, "sumatoria: " + OperacionesArreglo.suma(lista), "Resultado", 1);

    }
}
