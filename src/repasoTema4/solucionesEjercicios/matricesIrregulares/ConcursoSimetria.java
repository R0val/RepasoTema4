package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class ConcursoSimetria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {
            //Declarar la matriz
            int cols = scanner.nextInt();
            int rows = scanner.nextInt();
            scanner.nextLine();

            //Asignar valores a la matriz
            char[][] simetria = new char[rows][cols];
            char[] fila  = new char[rows];
            String input;
            boolean correcto = false;

            for (int row = 0; row < rows; row++) {
                while(!correcto){
                    input = scanner.nextLine();
                    if (input.length() == cols){
                        fila = input.toUpperCase().toCharArray();
                        correcto = true;
                    }
                }
                correcto = false;
                simetria[row] = fila;
            }

            //imprimir la matriz
            for (int row = 0; row < rows; row++) {
                System.out.println(Arrays.toString(simetria[row]));
            }
            System.out.println();

            //Variables de validacion
            boolean isRowsValid = false;
            boolean isColsValid = false;
            int validRowCounter = 0;
            int validColCounter = 0;
            int[] validezCols = new int[cols];
            int[] validezRows = new int[rows];
            char[] columna = new char[rows];
            char[] respaldoRows = new char[cols];
            char[] respaldoCols = new char[rows];

            //Calcular simetría de las filas
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++){
                    respaldoRows[col] = simetria[row][cols - col - 1];
                }
                if (Arrays.equals(respaldoRows, simetria[row]))
                    validezRows[row] = 1;
            }

            //Comprobar si todas las filas son simétricas
            for (int i : validezRows){
                validRowCounter+= i;
            }
            if (validRowCounter == validezRows.length)
                isRowsValid = true;

            //Calcular simetría de las columnas
            for (int col = 0; col < cols; col++) {
                for (int row = 0; row < rows; row++) {
                    columna[row] = simetria[row][col];
                    respaldoCols[row] = simetria[rows - row - 1][col];
                }
                if (Arrays.equals(respaldoCols, columna))
                    validezCols[col] = 1;
            }

            //Comprobar si todas las columnas son simétricas
            for (int i : validezCols){
                validColCounter+= i;
            }
            if (validColCounter == validezCols.length)
                isColsValid = true;

            //Comprueba si no hay islas
            char valido = 'X';

            // Comprobar si hay islas (piezas de papel 'X' totalmente desconectadas de sus 4 vecinos)
            boolean hayIslas = false;

            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    // Solo analizamos si hay papel
                    if (simetria[row][col] == valido) {
                        boolean tieneConexion = false;

                        // Comprobar vecino Arriba
                        if (row > 0 && simetria[row - 1][col] == valido) tieneConexion = true;
                        // Comprobar vecino Abajo
                        if (row < rows - 1 && simetria[row + 1][col] == valido) tieneConexion = true;
                        // Comprobar vecino Izquierda
                        if (col > 0 && simetria[row][col - 1] == valido) tieneConexion = true;
                        // Comprobar vecino Derecha
                        if (col < cols - 1 && simetria[row][col + 1] == valido) tieneConexion = true;

                        // Si es una 'X' y está completamente sola (ningún vecino es 'X'),
                        // a menos que la matriz sea de 1x1, es una pieza inválida/desconectada.
                        // (Nota: si rows == 1 y cols == 1, una única 'X' sí es válida).
                        if (!tieneConexion) {
                            hayIslas = true;
                        }
                    }
                }
            }

            //Imprime el resultado
            if (isRowsValid && isColsValid && !hayIslas)
                System.out.println("CORRECTO");
            else
                System.out.println("TRAMPOSO");
        }

    }
}
