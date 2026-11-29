package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

///
/// # Detecta si un número está en una matriz
///
/// Deberás indicar cuántas veces aparece el número y en qué posición.
///
/// La matriz se crea aleatoriamente y sus valores van del 0 al 9
///
public class BuscaNumero {
    public static void main(String args[]) {
        // Scanner lee el valor que se buscará y Random prepara una matriz de ejemplo.
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // La bandera indica si hubo alguna coincidencia; el contador registra todas las coincidencias.
        boolean encontrado = false;
        int apariciones = 0;
        int busqueda;

        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        // El recorrido completo permite informar todas las posiciones, no solo la primera.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(9);
            }
        }

        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }

        System.out.println("Ingresa el valor que quiere buscar: ");
        busqueda = input.nextInt();
        input.close();

        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[row].length; col++){
                if (matriz[row][col] == busqueda){
                    encontrado = true;
                    apariciones++;
                    System.out.println("El valor indicado se encuentra en la posición: [" + row + "][" + col + "]");
                }
            }
        }

        // Al terminar el recorrido se distingue entre una o más coincidencias y ninguna.
        if (encontrado)
            System.out.println("\nEl número " + busqueda + " aparece un total de " + apariciones + " vez/veces.");
        else
            System.out.println("El valor que busca no existe en la matriz");
    }
}
