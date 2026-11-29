package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Random;

///
/// # Busca el valor mayor y en qué posiciones se encuentra
///

public class BuscarMayor {
    public  static void main(String args[]) {
        // La matriz irregular tendrá tres filas con longitudes distintas.
        Random random = new Random();

        int[][] matrizIrregular = new int[3][];
        matrizIrregular[0] = new int[3];
        matrizIrregular[1] = new int[5];
        matrizIrregular[2] = new int[2];

        // Se asignan valores entre 0 y 49 recorriendo cada fila según su longitud.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                matrizIrregular[row][col] = random.nextInt(50);
            }
        }

        ///A partir de aquí comienza el ejercicio

        // Integer.MIN_VALUE sirve como centinela inicial menor que cualquier valor aleatorio generado.
        int mayor = Integer.MIN_VALUE;
        // El primer valor reemplazará el centinela y dejará el contador en 1.
        int aparicionesMayor = 1;

        // Si un valor supera el máximo, se actualizan máximo y contador; si lo iguala, se cuenta otra aparición.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col = 0; col < matrizIrregular[row].length; col++) {
                if (matrizIrregular[row][col] == mayor)
                    aparicionesMayor++;
                else if (matrizIrregular[row][col] > mayor) {
                    mayor = matrizIrregular[row][col];
                    aparicionesMayor = 1;
                }
            }
        }

        System.out.println("Mayor valor: " + mayor);
        System.out.println("Este valor aparece: " + aparicionesMayor + " vez/veces en: ");

        // Se hace una segunda pasada para localizar todas las coordenadas del máximo encontrado.
        for (int row = 0; row < matrizIrregular.length; row++) {
            for (int col =  0; col < matrizIrregular[row].length; col++) {
                if (matrizIrregular[row][col] == mayor)
                    System.out.print("Fila: " + row + " Columna: " + col);
            }
        }
    }
}
