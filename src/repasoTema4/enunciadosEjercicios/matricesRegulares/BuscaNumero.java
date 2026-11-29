package repasoTema4.enunciadosEjercicios.matricesRegulares;

import java.util.Random;
import java.util.Scanner;

///
/// # Busca un número en una matriz
///
/// Se proporciona una matriz regular con valores y tamaño aleatorios.
/// Pide al usuario un número e indica cuántas veces aparece y en qué posiciones.
/// Si no aparece, informa de que no se encuentra en la matriz.
///
/// ## Pista
/// En `RepasoMatrices2` puedes repasar el recorrido completo con dos bucles. Compara cada celda con el valor leído;
/// no detengas la búsqueda en la primera coincidencia si también necesitas contar e imprimir todas las posiciones.
///
public class BuscaNumero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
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
