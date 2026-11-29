package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;

///
/// # Busca el mayor y menor valor de una matriz
///
/// Indica el máximo y mínimo valor de la matriz. En caso de que este valor aparezca varias veces deberás indicarlo
///
/// La matriz se genera aleatoriamente y sus valores van del 0 al 9
///

public class EncuentraMayorMenor {
    public static void main(String[] args) {
        // La matriz aleatoria sirve como conjunto de datos para localizar extremos y contar sus apariciones.
        Random random = new Random();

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

        // Estos valores iniciales garantizan que el primer elemento recorrido pueda establecer cada extremo.
        int minimo = Integer.MAX_VALUE;
        int maximo = Integer.MIN_VALUE;

        int aparicionesMinimo = 0;
        int aparicionesMaximo = 0;

        // Se compara cada celda con los extremos encontrados hasta ese momento.
        for (int row  = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                if (matriz[row][col] == minimo)
                    aparicionesMinimo++;
                else if (matriz[row][col] < minimo){
                    minimo = matriz[row][col];
                    aparicionesMinimo = 1;
                }

                if (matriz[row][col] == maximo)
                    aparicionesMaximo++;
                else if (matriz[row][col] > maximo){
                    maximo = matriz[row][col];
                    aparicionesMaximo = 1;
                }
            }
        }

        System.out.println("El valor máximo de la matriz es: " + maximo
                + " que aparece un total de " + aparicionesMaximo + " vez/veces");
        System.out.println("El valor mínimo de la matriz es: " + minimo
                + " que aparece un total de " + aparicionesMinimo + " vez/veces");

    }
}
