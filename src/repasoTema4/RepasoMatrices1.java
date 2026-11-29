package repasoTema4;

import java.util.Arrays;

///
/// # En esta clase se repasa cómo se declaran las matrices.
///
/// Recuerda que matriz es el término por el que se conocen a los Arrays bidimensionales.
/// Siempre empezaremos a contar desde 0 ya que esta siempre es la primera posición de un Array.
///
public class RepasoMatrices1 {
    public static void main(String[] args) {

        // Una matriz en Java es un array que contiene otros arrays; se accede primero a la fila y luego a la columna.
        /// Matrices regulares
        // En una matriz regular todas las filas tienen la misma cantidad de columnas.
        //Declaración por partes de una matriz regular
        int[][] matrizRegular0;
        matrizRegular0 = new int[3][5];

        // También se puede declarar y crear la matriz en una sola instrucción.
        int[][] matrizRegular1 = new int[3][5];

        // Esta forma permite escribir explícitamente los valores iniciales de cada fila.
        int[][] matrizRegular2 = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0}
        };

        matrizRegular1[0][0] = 1; //Forma de darle un valor a una posición en concreto de la matriz

        // En una matriz irregular, cada fila puede tener una longitud distinta.
        /// Matrices irregulares
        // Primero se crea el array de filas; después se crea cada fila por separado.
        int[][] matrizIrregular1 = new int[3][];
        matrizIrregular1[0] = new int[5];
        matrizIrregular1[1] = new int[2];
        matrizIrregular1[2] = new int[3];

        // Se pueden crear las filas individualmente y asignarles sus valores.
        int[][] matrizIrregular2 = new int[3][];
        matrizIrregular2[0] = new int[]{1, 2, 3, 4, 5};
        matrizIrregular2[1] = new int[]{6, 7};
        matrizIrregular2[2] = new int[]{8, 9, 10};

        // La inicialización literal también permite expresar filas de longitudes diferentes.
        int[][] matrizIrregular3 = new int[][]{
            {1, 2, 3, 4, 5},
            {6, 7},
            {8, 9, 10}
        };
    }
}
