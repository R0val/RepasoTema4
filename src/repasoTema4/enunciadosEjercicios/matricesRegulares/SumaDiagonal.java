package repasoTema4.enunciadosEjercicios.matricesRegulares;

import java.util.Random;

///
/// # Suma las diagonales de una matriz
///
/// Se proporciona una matriz regular con tamaño y valores aleatorios.
/// Calcula e imprime la suma de la diagonal que comienza en la esquina superior izquierda
/// y la de la diagonal que comienza en la esquina inferior izquierda.
/// Si la matriz no es cuadrada, suma los elementos disponibles de cada diagonal.
///
/// ## Pista
/// En `RepasoMatrices2` puedes repasar cómo los índices de fila y columna recorren una matriz.
/// Observa cómo cambian ambos índices al avanzar por cada diagonal y limita el recorrido a las dimensiones disponibles.
///
public class SumaDiagonal {
    public static void main(String[] args) {
        Random random = new Random();

        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        for (int row = 0; row < matriz.length; row++) {
            for (int col = 0; col < matriz[0].length; col++) {
                matriz[row][col] = random.nextInt(9);
            }
        }

        // Escribe aquí la solución.
    }
}
