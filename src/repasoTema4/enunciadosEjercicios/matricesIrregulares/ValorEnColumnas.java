package repasoTema4.enunciadosEjercicios.matricesIrregulares;

import java.util.Random;

///
/// # Asigna valores recorriendo una matriz irregular por columnas
///
/// Se proporciona una matriz que se genera automáticamente
/// Asígnale valores consecutivos empezando por 0, recorriendo la matriz columna a columna,
/// y muestra el contenido de cada fila.
///
/// ## Pista
/// `RepasoMatrices1` explica la estructura irregular y `RepasoMatrices2` muestra cómo recorrerla por columnas.
/// Averigua primero cuántas columnas tiene la fila más larga y comprueba que cada fila tenga la columna actual.
///
public class ValorEnColumnas {
    public static void main(String[] args) {
        Random random = new Random();

        int[][] matrizIrregular = new int[random.nextInt(9) + 1][];
        for (int row = 0; row < matrizIrregular.length; row++) {
            matrizIrregular[row] = new int[random.nextInt(9) + 1];
        }

        // Escribe aquí la solución.
    }
}
