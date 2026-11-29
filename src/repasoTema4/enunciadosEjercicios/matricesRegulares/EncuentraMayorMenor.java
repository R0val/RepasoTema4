package repasoTema4.enunciadosEjercicios.matricesRegulares;

import java.util.Random;

///
/// # Busca el mayor y el menor valor de una matriz
///
/// Se proporciona una matriz regular con tamaño y valor aleatorios.
/// Encuentra e imprime el valor máximo y el mínimo, indicando cuántas veces aparece cada uno.
///
public class EncuentraMayorMenor {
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
