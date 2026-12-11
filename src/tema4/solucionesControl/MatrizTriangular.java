package tema4.solucionesControl;

import java.util.Scanner;

public class MatrizTriangular {
    public static void main(String[] args) {
        // Declaración de variables
        Scanner scanner = new Scanner(System.in);
        int[][] matriz;
        int size;
        boolean esValido = true;
        boolean hayInferior = false;
        boolean haySuperior = false;
        boolean soloHayUno = false;

        // Definición del tamaño de la matriz
        size = scanner.nextInt();
        matriz = new int[size][size];

        // Asignación de valores a la matriz
        for (int row = 0; row < matriz.length; row++) {
            for (int col = 0; col < matriz[row].length; col++) {
                matriz[row][col] = scanner.nextInt();
            }
        }
        scanner.close();

        // Cálculo de si la matriz es triangular

        // Primero se calcula si la diagonal de la matriz existe
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][i] == 0)
                esValido = false;
        }

        /*
         * Se hace un bucle en el que se recorren las coordenadas de la diagonal (0,0)(1, 1) etc
         * Si la diagonal tiene valores distintos a 0 a ambos lados (en este caso se examinarán
         * todas las posiciones a la derecha y debajo de la coordenada de la diagonal),
         * entonces no existe un triángulo
         */

        // Se declaran dos variables auxiliares para simplificar la lectura del código
        int abajo = 0;
        int arriba = 0;
        for (int diag = 0; diag < matriz.length - 1; diag++) {
            for (int i = 1; i < matriz.length - diag; i++) {
                abajo = matriz[diag + i][diag];
                arriba = matriz[diag][diag + i];

                if (abajo != 0)
                    hayInferior = true;
                if (arriba != 0)
                    haySuperior = true;
            }
        }

        //Si hay valores distintos a 0 a ambos lados de la diagonal, no es valido
        if (hayInferior && haySuperior)
            esValido = false;

        /*
         * Si solo hay valores distintos a 0 en uno de los lados de la diagonal, se activa
         * el boolean soloHayUno y se procede a examinar el lado en el que haya valores
         * para comprobar si ese triángulo es válido
         */

        if (hayInferior || haySuperior)
            soloHayUno = true;

        /*
         * Se calcula si el triángulo es válido
         */
        if (hayInferior && soloHayUno) {
            for (int diag = 0; diag < matriz.length - 1; diag++) {
                for (int i = 1; i < matriz.length - diag; i++) {
                    abajo = matriz[diag + i][diag];

                    if (abajo == 0) {
                        esValido = false;
                    }
                }
            }

        }
        else if (haySuperior && soloHayUno) {
            for (int diag = 0; diag < matriz.length - 1; diag++) {
                for (int i = 1; i < matriz.length - diag; i++) {
                    arriba = matriz[diag][diag + i];

                    if (arriba == 0) {
                        esValido = false;
                    }
                }
            }

        }

        // Impresión del resultado
        if (esValido)
            System.out.println("SI");
        else
            System.out.println("NO");
    }
}

