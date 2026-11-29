package repasoTema4;

import java.util.Arrays;

///
/// # En esta clase se repasa cómo imprimir y recorrer matrices
///
public class RepasoMatrices2 {
    public static void main(String[] args) {

        // Este ejemplo muestra cómo mostrar y recorrer matrices regulares e irregulares.
        ///Imprimir matrices (regulares e irregulares)

        //Declaramos la matriz que usaremos
        int[][] matrizRegular = new int[3][5];

        // Cada elemento de matrizRegular es una fila; Arrays.toString muestra sus valores en una línea.
        /// En matrizRegular[x], x es el número de la fila
        System.out.println(Arrays.toString(matrizRegular[0]));
        System.out.println(Arrays.toString(matrizRegular[1]));
        System.out.println(Arrays.toString(matrizRegular[2]));

        System.out.println();

        // El bucle exterior visita todas las filas, así no hay que escribir una instrucción por fila.
        for (int i = 0; i < matrizRegular.length; i++) {
            System.out.println(Arrays.toString(matrizRegular[i]));
        }

        System.out.println();

        ///Dar valor, recorrer e imprimir una matriz regular

        int contador = 0;   //Esta variable asignará valores a la matriz

        // El bucle exterior fija la fila y el interior recorre sus columnas de izquierda a derecha.
        for (int row = 0; row < matrizRegular.length; row++) {
            for (int col = 0; col < matrizRegular[row].length; col++) {
                matrizRegular[row][col] = contador;
                System.out.print(matrizRegular[row][col] + " ");
                contador++;
            }
            System.out.println(); // Salto de línea al terminar cada fila
        }

        System.out.println();
        contador = 0;   //Reseteamos contador

        // Para recorrer por columnas se invierte el orden de los bucles: primero columna y luego fila.
        //Paso 1: Rellenar columna a columna
        for (int col = 0; col < matrizRegular[0].length; col++) {
            for (int row = 0; row < matrizRegular.length; row++) {
                matrizRegular[row][col] = contador;
                contador++;
            }
        }

        //Paso 2: Imprimir la matriz resultante fila a fila para verla ordenada
        for (int row = 0; row < matrizRegular.length; row++) {
            for (int col = 0; col < matrizRegular[row].length; col++) {
                System.out.print(matrizRegular[row][col] + " ");
            }
            System.out.println();
        }

        System.out.println();

        /// Dar valor, recorrer e imprimir una matriz irregular

        //Declaración de la matriz irregular (3 filas: 5, 2 y 3 columnas)
        int[][] matrizIrregular = new int[3][];
        matrizIrregular[0] = new int[5];
        matrizIrregular[1] = new int[2];
        matrizIrregular[2] = new int[3];

        contador = 0;   //Esta variable asignará valores a la matriz

        ///Dar valores y recorrer el array fila a fila (funciona igual que en una regular)
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = contador;
                System.out.print(matrizIrregular[row][col] + " ");
                contador++;
            }
            System.out.println(); //Salto de línea al terminar cada fila
        }

        System.out.println();
        contador = 0;   // Reseteamos contador

        ///Dar valores y recorrer el array columna a columna

        // Primero buscamos cuál es la longitud máxima entre todas las filas
        int maxCols = 0;
        for (int row = 0; row < matrizIrregular.length; row++) {
            if (matrizIrregular[row].length > maxCols) {
                maxCols = matrizIrregular[row].length;
            }
        }

        // En una matriz irregular no todas las filas tienen la columna actual, por eso se comprueba el límite.
        for (int col = 0; col < maxCols; col++) {
            for (int row = 0; row < matrizIrregular.length; row++) {
                if (col < matrizIrregular[row].length) {
                    matrizIrregular[row][col] = contador;
                    contador++;
                }
            }
        }

        // La impresión sigue usando la longitud propia de cada fila.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                System.out.print(matrizIrregular[row][col] + " ");
            }
            System.out.println();
        }
    }
}
