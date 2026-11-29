package repasoTema4.solucionesEjercicios.matricesIrregulares;

///
/// # Rellena secuencialmente la matriz y suma las filas
///

public class RellenarMatriz {
    public static void main(String[] args) {
        // Las filas tienen tamaños distintos, definidos explícitamente al crear la matriz.
        int[][] matrizIrregular = new int[4][];
        matrizIrregular[0] = new int[2];
        matrizIrregular[1] = new int[4];
        matrizIrregular[2] = new int[1];
        matrizIrregular[3] = new int[3];

        // incremental da valores consecutivos; suma acumula los valores de la fila actual.
        int incremental = 0;
        int suma = 0;

        // El recorrido por filas visita todas las celdas aunque cada fila tenga una longitud distinta.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = incremental;
                incremental++;
            }
        }

        // Al completar cada fila se imprime su suma y se reinicia el acumulador.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                suma  += matrizIrregular[row][col];
            }
            System.out.println("La suma de valores de la fila es: " + suma);
            suma = 0;
        }
    }
}
