/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperaturas;

/**
 *
 * @author macbookair13
 */
public class RegistroTemperaturas {

    public static void main(String[] args) {
        // Nombres de ciudades y días 
        String[] ciudades = {"Babahoyo", "Guayaquil"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        // Temperaturas: [ciudad][día][semana]
        // Aquí definimos 2 ciudades, 7 días y 2 semanas.
        double[][][] temperaturas = {
            // Ciudad 0: Babahoyo (7 días x 2 semanas)
            {
                {26.0, 26.5}, // Lunes  (sem1, sem2)
                {26.2, 27.0}, // Martes
                {25.8, 26.1}, // Miércoles
                {26.5, 27.2}, // Jueves
                {25.9, 26.4}, // Viernes
                {26.7, 27.1}, // Sábado
                {27.0, 26.8}  // Domingo
            },
            // Ciudad 1: Guayaquil (7 días x 2 semanas)
            {
                {28.0, 28.3}, // Lunes
                {28.5, 28.1}, // Martes
                {27.8, 28.0}, // Miércoles
                {29.0, 28.7}, // Jueves
                {28.2, 28.6}, // Viernes
                {29.1, 29.3}, // Sábado
                {28.9, 29.0}  // Domingo
            }
        };

        // Validaciones básicas (asumiendo estructura consistente)
        int numCiudades = ciudades.length;
        int numDias = dias.length;
        int numSemanas = temperaturas[0][0].length; // 2 en este ejemplo

        System.out.println("=== Registro de Temperaturas (°C) ===");

        // Para cada ciudad y cada semana calculamos el promedio de sus 7 días
        for (int c = 0; c < numCiudades; c++) {
            System.out.println("\nCiudad: " + ciudades[c]);

            for (int s = 0; s < numSemanas; s++) {
                double suma = 0.0;

                // Sumamos los 7 días de la semana 's' para la ciudad 'c'
                for (int d = 0; d < numDias; d++) {
                    suma += temperaturas[c][d][s];
                }

                double promedio = suma / numDias;

                // Mostrar promedio con 2 decimales
                System.out.printf("  Semana %d - Promedio: %.2f °C%n", s + 1, promedio);

                // (Opcional) mostrar los valores diarios de esa semana
                System.out.print("    Valores: ");
                for (int d = 0; d < numDias; d++) {
                    System.out.printf("%s: %.1f  ", dias[d], temperaturas[c][d][s]);
                }
                System.out.println();
            }
        }

        System.out.println("\nFin del registro.");
    }
}

