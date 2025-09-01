

package com.mycompany.busquedamatriz;

public class BusquedaMatriz {
  public static void main(String[] args) {
        // Matriz 2x2
        int[][] matriz = {
            {2, 4},
            {6, 8}
        };

        int valorBuscado = 4; // Número que quieres buscar

        // Recorremos la matriz para buscar el valor
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valorBuscado) {
                    System.out.println("Valor encontrado en posición [" + i + "][" + j + "]");
                }
            }
        }
    }
} 
    
    