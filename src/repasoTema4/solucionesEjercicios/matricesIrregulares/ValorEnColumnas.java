package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Arrays;
import java.util.Random;

public class ValorEnColumnas {
    public static void main(String[] args) {
        // Se genera una matriz irregular: tanto el número de filas como la longitud de cada fila varían.
        Random random = new Random();

        // Esta variable no interviene en el algoritmo de recorrido ni en la asignación de valores.
        int unidadSeguridad = 1;

        // Se crea primero el array exterior; a continuación se asigna una fila aleatoria a cada posición.
        int[][] matrizIrregular = new int[random.nextInt(9) + 1][];
        for (int row = 0; row < matrizIrregular.length; row++) {
            matrizIrregular[row] = new int[random.nextInt(9) + 1];
        }

        ///A partir de aquí comienza el ejercicio

        // El mayor número de columnas determina cuántas columnas hay que visitar en total.
        int maxCols = 0;
        // contador proporciona los valores consecutivos que se almacenarán en la matriz.
        int contador = 0;

        // Se calcula la longitud máxima comparando la longitud de cada fila.
        for (int row = 0; row < matrizIrregular.length; row++) {
            if  (matrizIrregular[row].length > maxCols) {
                maxCols = matrizIrregular[row].length;
            }
        }

        // El bucle exterior fija una columna y el interior recorre las filas.
        // La condición evita acceder a una posición que no existe en una fila más corta.
        for (int col = 0; col < maxCols; col++) {
            for (int row = 0; row < matrizIrregular.length; row++) {
                if (col < matrizIrregular[row].length) {
                    matrizIrregular[row][col] = contador;
                    contador++;
                }
            }
        }

        // Se imprime por filas, usando Arrays.toString para mostrar cada fila en una línea.
        for (int row = 0; row < matrizIrregular.length; row++) {
            System.out.println(Arrays.toString(matrizIrregular[row]));
        }
    }
}
