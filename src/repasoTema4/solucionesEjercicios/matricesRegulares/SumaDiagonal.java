package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;

///
/// # Suma las dos diagonales de la matriz partiendo de las esquinas superior en inferior izquierdas
///
/// La matriz se genera aleatoriamente y sus valores van del 0 al 8.
///

public class SumaDiagonal {
    public static void main(String[] args) {
        // Se eligen por separado las dimensiones, por lo que la matriz puede ser rectangular.
        Random random = new Random();

        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        // Se inicializa cada posición con un entero aleatorio entre 0 y 8.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(9);
            }
        }

        // Mostrar las filas permite comprobar visualmente qué posiciones se sumarán.
        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }
        System.out.println();

        ///A partir de aquí comienza el ejercicio

        int sumaDiagonal1 = 0;
        int sumaDiagonal2 = 0;
        // En una matriz rectangular, la diagonal no puede tener más elementos que su dimensión menor.
        int longitudDiagonal = Math.min(matriz.length, matriz[0].length);

        // En la diagonal superior izquierda, fila y columna tienen el mismo índice.
        // La diagonal inferior izquierda comienza en la última fila y sube al avanzar por las columnas.
        // Ambas sumas se calculan en el mismo recorrido, limitado por longitudDiagonal.
        for (int row = 0; row < longitudDiagonal; row++){
            sumaDiagonal1 += matriz[row][row];
            sumaDiagonal2 += matriz[matriz.length - 1 - row][row];
        }

        System.out.println("La primera diagonal es: " + sumaDiagonal1);
        System.out.println("La segunda diagonal es: " + sumaDiagonal2);
    }
}
