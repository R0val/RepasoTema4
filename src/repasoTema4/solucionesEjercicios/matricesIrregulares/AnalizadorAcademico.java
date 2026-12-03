package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Arrays;
import java.util.Random;

public class AnalizadorAcademico {
    public static void main(String[] args) {
        Random random = new Random();
        int[][] notas = new int[random.nextInt(10) + 1][];

        for (int row = 0; row < notas.length; row++) {
            notas[row] = new int[random.nextInt(10) + 1];
            for (int col = 0; col < notas[row].length; col++) {
                notas[row][col] = random.nextInt(11);
            }
        }

        int sumatorio = 0;
        double media;

        for (int row = 0; row < notas.length; row++) {
            Arrays.sort(notas[row]);
            for (int col = 0; col < notas[row].length; col++) {
                if ((col != 0 && col != notas[row].length - 1) && notas[row].length > 2) {
                    System.out.print(notas[row][col] + " ");
                    sumatorio += notas[row][col];
                }
                else if (notas[row].length == 2) {
                    sumatorio += notas[row][col];
                }
                else if (notas[row].length == 1) {
                    sumatorio = notas[row][col];
                }
            }
            System.out.println();

            media = (double) sumatorio / (notas[row].length - 2);
            System.out.println("La nota media del grupo " + (row + 1)
                    + " es: " + media);
            sumatorio = 0;
        }
    }
}
