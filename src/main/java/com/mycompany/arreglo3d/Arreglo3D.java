package com.mycompany.arreglo3d;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author PC
 */
public class Arreglo3D {

    public static void main(String[] args) {
       // Lista de ciudades, días y semanas
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int semanas = 4;
        
        // Matriz 3D: temperaturas[ciudad][día][semana]
        int[][][] temperaturas = {
            { // Quito
                {18, 20, 19, 21}, // Lunes
                {17, 19, 18, 20}, // Martes
                {16, 18, 17, 19}, // Miércoles
                {19, 21, 20, 22}, // Jueves
                {20, 22, 21, 23}, // Viernes
                {18, 19, 18, 20}, // Sábado
                {17, 18, 19, 20}  // Domingo
            },
            { // Guayaquil
                {28, 29, 30, 31},
                {27, 28, 29, 30},
                {26, 27, 28, 29},
                {29, 30, 31, 32},
                {30, 31, 32, 33},
                {28, 29, 30, 31},
                {27, 28, 29, 30}
            },
            { // Cuenca
                {15, 16, 15, 16},
                {14, 15, 14, 15},
                {13, 14, 13, 14},
                {16, 17, 16, 17},
                {17, 18, 17, 18},
                {15, 16, 15, 16},
                {14, 15, 14, 15}
            }
        };
        
        // Calcular promedios con bucles anidados
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("\nPromedios de " + ciudades[i] + ":");
            
            for (int s = 0; s < semanas; s++) {
                int suma = 0;
                
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[i][d][s]; // acumulamos las temperaturas
                }
                
                double promedio = (double) suma / dias.length;
                System.out.printf("  Semana %d: %.2f °C%n", (s + 1), promedio);
            }
        }
    }
}    
                
                
        
    

