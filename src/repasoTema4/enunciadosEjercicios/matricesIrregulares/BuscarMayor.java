package repasoTema4.enunciadosEjercicios.matricesIrregulares;

import java.util.Random;

///
/// # Busca el mayor valor de una matriz irregular
///
/// La matriz tiene tres filas de longitudes 3, 5 y 2, y contiene valores aleatorios entre 0 y 49.
/// Encuentra el valor máximo, indica cuántas veces aparece y muestra todas las posiciones en las que se encuentra.
///
/// ## Pista
/// En `RepasoMatrices2` puedes repasar el recorrido de cada fila irregular. Primero localiza el máximo y cuenta sus apariciones;
/// después vuelve a recorrer la matriz para mostrar todas las coordenadas que contienen ese valor.
///
public class BuscarMayor {
    public static void main(String[] args) {
        Random random = new Random();

        int[][] matrizIrregular = new int[3][];
        matrizIrregular[0] = new int[3];
        matrizIrregular[1] = new int[5];
        matrizIrregular[2] = new int[2];

        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = random.nextInt(50);
            }
        }

        // Escribe aquí la solución.
    }
}
