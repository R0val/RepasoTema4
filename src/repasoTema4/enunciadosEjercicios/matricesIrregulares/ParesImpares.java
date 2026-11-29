package repasoTema4.enunciadosEjercicios.matricesIrregulares;

import java.util.Random;

///
/// # Cuenta los números pares e impares de una matriz irregular
///
/// Dada una matriz irregular creada aleatoriamente, indica cuántos son pares y cuántos impares.
///
public class ParesImpares {
    public static void main(String[] args) {
        Random random = new Random();

        int[][] matrizIrregular = new int[random.nextInt(9) + 1][];
        for (int row = 0; row < matrizIrregular.length; row++) {
            matrizIrregular[row] = new int[random.nextInt(9) + 1];
        }

        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = random.nextInt(50);
            }
        }

        // Escribe aquí la solución.
    }
}
