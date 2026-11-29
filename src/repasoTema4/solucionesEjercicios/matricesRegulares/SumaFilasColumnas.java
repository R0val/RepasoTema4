package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;

///
/// # Suma todas las filas y columnas de una matriz
///
/// Deberás imprimir la suma de las filas y columnas de la matriz y luego, la suma de todos los valores de la misma
///
/// La matriz se genera aleatoriamente y sus valores van del 0 al 8.
///

public class SumaFilasColumnas {
    public static void main(String[] args) {
        // Random permite crear dimensiones y contenido distintos en cada ejecución.
        Random random = new Random();

        // Se elige independientemente entre 1 y 9 filas y columnas. La matriz sigue siendo regular:
        // todas sus filas tienen la misma longitud.
        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        // Se visita cada celda por filas y se le asigna un entero aleatorio entre 0 y 8.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(9);
            }
        }

        // Arrays.toString representa en una línea todos los valores de una fila.
        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }
        System.out.println();

        ///A partir de aquí comienza el ejercicio

        // Cada objetivo necesita su propio acumulador: sumaFila, sumaColumna y sumaTotal.
        int sumaTotal = 0;
        int sumaFila = 0;
        int sumaColumna = 0;

        System.out.println("Suma de todas las filas");
        // El bucle exterior selecciona una fila y el interior suma sus columnas.
        // Después de mostrar la suma, se pone a cero para empezar la siguiente fila.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                sumaFila += matriz[row][col];
            }
            System.out.println("La suma de valores de la fila " + row + " es: " + sumaFila);
            sumaFila = 0;
        }
        System.out.println();

        System.out.println("Suma de todas las columnas");
        // Aquí se intercambia el orden de los bucles: se fija una columna y se recorren las filas.
        // También se reinicia el acumulador tras mostrar cada suma.
        for (int col = 0; col < matriz[0].length; col++){
            for (int row = 0; row < matriz.length; row++){
                sumaColumna += matriz[row][col];
            }
            System.out.println("La suma de valores de la columna " + col + " es: " + sumaColumna);
            sumaColumna = 0;
        }
        System.out.println();

        System.out.println("Suma de todos los valores de la matriz");
        // La suma total recorre cada celda una vez y conserva el acumulado hasta el final.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                sumaTotal+= matriz[row][col];
            }
        }
        System.out.println("La suma de todos los elementos es: " + sumaTotal);
    }
}
