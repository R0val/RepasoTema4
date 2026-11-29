package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Random;

public class ParesImpares {
    public static  void main(String args[]) {
        // Se crea una cantidad aleatoria de filas y cada una recibe una longitud independiente.
        Random random = new Random();

        //Crear una matriz irregular aleatoria
        int[][] matrizIrregular = new int[random.nextInt(9) + 1][];
        for (int row = 0; row < matrizIrregular.length; row++) {
            matrizIrregular[row] = new int[random.nextInt(9) + 1];
        }

        // Se asigna a cada celda un valor entre 0 y 49.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = random.nextInt(50);
            }
        }

        // Los contadores empiezan en cero y se incrementan según el resto al dividir por dos.
        int pares = 0;
        int impares = 0;

        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                if  (matrizIrregular[row][col] % 2 == 0)
                    pares++;
                else
                    impares++;
            }
        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
    }
}
