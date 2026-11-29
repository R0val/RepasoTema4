package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;

///
/// # Suma todas las filas y columnas de una matriz
///
/// Deberás imprimir la suma de las filas y columnas de la matriz y luego, la suma de todos los valores de la misma
///
/// La matriz se genera aleatoriamente y sus valores van del 0 al 9
///

public class SumaFilasColumnas {
    public static void main(String[] args) {
        // Random permite crear dimensiones y contenido distintos en cada ejecución.
        Random random = new Random();

        // Se eligen entre 1 y 9 filas y columnas; cada celda recibe un entero entre 0 y 8.
        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(9);
            }
        }

        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }
        System.out.println();

        // Se usan acumuladores separados para las sumas parciales y la suma global.
        int sumaTotal = 0;
        int sumaFila = 0;
        int sumaColumna = 0;

        System.out.println("Suma de todas las filas");
        // Para cada fila se suman sus columnas y se reinicia el acumulador antes de la siguiente.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                sumaFila += matriz[row][col];
            }
            System.out.println("La suma de valores de la fila " + row + " es: " + sumaFila);
            sumaFila = 0;
        }
        System.out.println();

        System.out.println("Suma de todas las columnas");
        // Aquí se fija la columna y se recorren las filas para sumar verticalmente.
        for (int col = 0; col < matriz[0].length; col++){
            for (int row = 0; row < matriz.length; row++){
                sumaColumna += matriz[row][col];
            }
            System.out.println("La suma de valores de la columna " + col + " es: " + sumaColumna);
            sumaColumna = 0;
        }
        System.out.println();

        System.out.println("Suma de todos los valores de la matriz");
        // La suma total visita cada celda una vez, igual que un recorrido completo por filas.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                sumaTotal+= matriz[row][col];
            }
        }
        System.out.println("La suma de todos los elementos es: " + sumaTotal);
    }
}
