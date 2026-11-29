package repasoTema4.enunciadosEjercicios.matricesRegulares;

import java.util.Random;

///
/// # Suma las filas y columnas de una matriz
///
/// Se proporciona una matriz regular con tamaño y valores aleatorios.
/// Imprime la suma de cada fila, la suma de cada columna y la suma total de todos sus valores.
///
/// ## Pista
/// Repasa los bucles anidados de `RepasoMatrices2`: para las columnas, cambia cuál de los índices avanza en el bucle exterior.
/// Usa un acumulador y recuerda reiniciarlo después de calcular cada suma parcial.
///
public class SumaFilasColumnas {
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
