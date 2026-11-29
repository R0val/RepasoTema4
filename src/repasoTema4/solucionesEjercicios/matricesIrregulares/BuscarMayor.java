package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Random;

///
/// # Busca el valor mayor y en qué posiciones se encuentra
///

public class BuscarMayor {
    public  static void main(String args[]) {
        Random random = new Random();

        int[][] matrizIrregular = new int[3][];
        matrizIrregular[0] = new int[3];
        matrizIrregular[1] = new int[5];
        matrizIrregular[2] = new int[2];

        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = random.nextInt(50);
            }
        }

        int mayor = Integer.MIN_VALUE;
        int aparicionesMayor = 1;

        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                if (matrizIrregular[row][col] == mayor)
                    aparicionesMayor++;
                else if (matrizIrregular[row][col] > mayor) {
                    mayor = matrizIrregular[row][col];
                    aparicionesMayor = 1;
                }
            }
        }

        System.out.println("Mayor valor: " + mayor);
        System.out.println("Este valor aparece: " + aparicionesMayor + " vez/veces en: ");

        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                if (matrizIrregular[row][col] == mayor)
                    System.out.print("Fila: " + row + " Columna: " + col);
            }
        }
    }
}
