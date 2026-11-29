package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Random;

public class ParesImpares {
    public static  void main(String args[]) {
        // Random hace que el número de filas y la longitud de cada fila varíen en cada ejecución.
        Random random = new Random();

        // Se crea el array de filas sin crearlas todavía.
        int[][] matrizIrregular = new int[random.nextInt(9) + 1][];
        // Cada fila recibe de forma independiente entre 1 y 9 posiciones.
        for (int row = 0; row < matrizIrregular.length; row++) {
            matrizIrregular[row] = new int[random.nextInt(9) + 1];
        }

        // Se recorren las longitudes reales de las filas y se asignan valores entre 0 y 49.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = random.nextInt(50);
            }
        }

        ///A partir de aquí comienza el ejercicio

        // Cada elemento se clasificará como par o impar; % 2 devuelve el resto de dividirlo entre dos.
        int pares = 0;
        int impares = 0;

        // Un recorrido completo cuenta cada elemento exactamente una vez, incluso con filas desiguales.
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
