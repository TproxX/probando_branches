package com.example.jercicio2;

import javax.swing.JOptionPane;

public class OperacionesArreglo {
    public static int suma(String lista[]) {
        int sumatoria = 0;
        try {
            for (int i = 0; i < lista.length; i++) {
                sumatoria += Integer.parseInt(lista[i]);

            }
        } catch (NumberFormatException e) {
            sumatoria = 0;
            JOptionPane.showMessageDialog(null, "El numero no es valido");

        }
        return sumatoria;

    }
}
