package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Arrays;
import java.util.Random;

public class ValorEnColumnas {
    public static void main(String[] args) {
        // Se genera una matriz irregular: tanto el número de filas como la longitud de cada fila varían.
        Random random = new Random();

        int unidadSeguridad = 1;

        //Crear una matriz irregular aleatoria
        int[][] matrizIrregular = new int[random.nextInt(9) + 1][];
        for (int row = 0; row < matrizIrregular.length; row++) {
            matrizIrregular[row] = new int[random.nextInt(9) + 1];
        }

        // Para recorrer por columnas hace falta conocer la fila más larga.
        int maxCols = 0;
        int contador = 0;

        for (int row = 0; row < matrizIrregular.length; row++) {
            if  (matrizIrregular[row].length > maxCols) {
                maxCols = matrizIrregular[row].length;
            }
        }

        // Se avanza columna a columna y se omiten las filas que no llegan a esa columna.
        for (int col = 0; col < maxCols; col++) {
            for (int row = 0; row < matrizIrregular.length; row++) {
                if (col < matrizIrregular[row].length) {
                    matrizIrregular[row][col] = contador;
                    contador++;
                }
            }
        }

        for (int row = 0; row < matrizIrregular.length; row++) {
            System.out.println(Arrays.toString(matrizIrregular[row]));
        }
    }
}
