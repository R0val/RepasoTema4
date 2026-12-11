package tema4.solucionesControl;

import java.util.Scanner;

public class QuesoCuadrado {
    public static void main(String[] args) {
        //Declaración de variables
        Scanner scanner = new Scanner(System.in);
        int[][] queso;
        int rows;
        int cols;
        int valorActual = 0;
        int valorMaximo = 0;

        //Definición del tamaño de la matriz
        rows = scanner.nextInt();
        cols = scanner.nextInt();
        queso = new int [rows][cols];

        //Asignación de valores a la matriz
        for (int row = 0; row < queso.length; row++) {
            for (int col = 0; col < queso[row].length; col++) {
                queso[row][col] = scanner.nextInt();
            }
        }
        scanner.close();

        //Calculo de la porción con suma de valores más alta
        /*
         * Se descarta la lectura de la última fila y la última columna,
         * pues sus valores serán tenidos en cuenta al recorrer las penúltimas filas y columnas.
         * Al recorrer la matriz, se leerán los valores a la derecha, debajo y esquina inferior
         * derecha de la posición actual
         */
        for (int row = 0; row < queso.length - 1; row ++) {
            for (int col = 0; col < queso[row].length - 1; col++) {

                /*
                 * Se define el valor de la suma del cuadrado en el que la posición actual
                 * ocupa la esquina superior izquierda
                 */
                valorActual = queso[row][col] +		//posición actual
                        queso[row + 1][col] + 		//posición inferior
                        queso[row][col + 1] +		//posición derecha
                        queso[row + 1][col + 1];	//posición inferior derecha

                //Si el valor actual es mayor al anterior máximo, el valor actual es el nuevo máximo
                if (valorActual > valorMaximo)
                    valorMaximo = valorActual;
            }
        }

        //Se imprime el máximo
        System.out.println(valorMaximo);
    }
}
