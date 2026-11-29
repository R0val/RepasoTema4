package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;

///
/// # Suma las dos diagonales de la matriz partiendo de las esquinas superior en inferior izquierdas
///
/// La matriz se genera aleatoriamente y sus valores van del 0 al 9
///

public class SumaDiagonal {
    public static void main(String[] args) {
        // Se construye una matriz rectangular aleatoria para practicar el acceso por índices.
        Random random = new Random();

        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(9);
            }
        }

        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }
        System.out.println();

        int sumaDiagonal1 = 0;
        int sumaDiagonal2 = 0;
        // Una diagonal solo puede avanzar mientras haya tanto una fila como una columna disponibles.
        int longitudDiagonal = Math.min(matriz.length, matriz[0].length);

        // La primera diagonal usa índices iguales; la otra parte de la última fila y avanza por columnas.
        for (int row = 0; row < longitudDiagonal; row++){
            sumaDiagonal1 += matriz[row][row];
            sumaDiagonal2 += matriz[matriz.length - 1 - row][row];
        }

        System.out.println("La primera diagonal es: " + sumaDiagonal1);
        System.out.println("La segunda diagonal es: " + sumaDiagonal2);
    }
}
