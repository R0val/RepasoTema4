package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

///
/// # Detecta si un número está en una matriz
///
/// Deberás indicar cuántas veces aparece el número y en qué posición.
///
/// La matriz se crea aleatoriamente y sus valores van del 0 al 9.
///
public class BuscaNumero {
    public static void main(String args[]) {
        // Scanner permite leer el dato escrito por teclado; Random prepara una matriz distinta en cada ejecución.
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Se escogen entre 1 y 9 filas y columnas. Los valores aleatorios posibles son de 0 a 8.
        int[][] matriz = new int[random.nextInt(9) + 1][random.nextInt(9) + 1];
        // Se muestra la matriz antes de pedir el número, para que el usuario pueda consultarla.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(9);
            }
        }

        ///A partir de aquí comienza el ejercicio

        // La bandera distingue entre cero coincidencias y al menos una; el contador las cuantifica.
        boolean encontrado = false;
        int apariciones = 0;
        int busqueda;

        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }

        // nextInt espera que se introduzca un entero; después se cierra la entrada estándar asociada al Scanner.
        System.out.println("Ingresa el valor que quiere buscar: ");
        busqueda = input.nextInt();
        input.close();

        // Se recorre toda la matriz para encontrar todas las coincidencias y conservar sus coordenadas.
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[row].length; col++){
                if (matriz[row][col] == busqueda){
                    encontrado = true;
                    apariciones++;
                    System.out.println("El valor indicado se encuentra en la posición: [" + row + "][" + col + "]");
                }
            }
        }

        // El mensaje final depende de si la bandera cambió durante el recorrido.
        if (encontrado)
            System.out.println("\nEl número " + busqueda + " aparece un total de " + apariciones + " vez/veces.");
        else
            System.out.println("El valor que busca no existe en la matriz");
    }
}
