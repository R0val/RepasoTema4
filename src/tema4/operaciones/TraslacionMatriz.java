package tema4.operaciones;

import java.util.Arrays;

public class TraslacionMatriz {
    public static void main(String[] args){
        int[][] origen = new int[][]{
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25},
        };

        int[] copia = new int[5];

        int[][] destino = new int[5][5];
        int posDestino = 0;

        for (int col = 0; col < origen[0].length; col++) {
            for (int row = 0; row < origen.length; row++) {
                copia[row] = origen[row][col];
                posDestino++;
            }
            System.arraycopy(copia, 0, destino[col], 0, copia.length);
            posDestino = 0;
        }

        for (int row = 0; row < destino.length; row++) {
            System.out.println(Arrays.toString(destino[row]));
        }
    }
}
