package repasoTema4.solucionesEjercicios.matricesIrregulares;

///
/// # Rellena secuencialmente la matriz y suma las filas
///

public class RellenarMatriz {
    public static void main(String[] args) {
        // Primero se crea el array de filas; cada fila se reserva por separado y puede tener otro tamaño.
        int[][] matrizIrregular = new int[4][];
        matrizIrregular[0] = new int[2];
        matrizIrregular[1] = new int[4];
        matrizIrregular[2] = new int[1];
        matrizIrregular[3] = new int[3];

        // incremental conserva la secuencia entre filas; suma se usa como acumulador temporal de una fila.
        int incremental = 0;
        int suma = 0;

        // El bucle exterior selecciona una fila y el interior usa su longitud real para no salir de sus límites.
        // El contador incremental solo aumenta al asignar una celda, por lo que la secuencia continúa entre filas.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = incremental;
                incremental++;
            }
        }

        // Se suma una fila completa, se muestra el resultado y se reinicia suma antes de pasar a la siguiente.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                suma  += matrizIrregular[row][col];
            }
            System.out.println("La suma de valores de la fila es: " + suma);
            suma = 0;
        }
    }
}
