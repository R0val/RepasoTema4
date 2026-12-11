package tema4.operaciones;

import java.util.Arrays;

///
/// # Traslado de valores dentro de un mismo Array
///

public class TraslacionMismoArray {
    public static void main(String[] args) {
        int[] datos = {10, 20, 30, 40, 50, 0};
        //Objetivo:[10, 99, 20, 30, 40, 50]
        int nuevoValor = 99;

        /*
         *  Declaramos desde donde se hace la copia (datos)
         *  Copiamos desde la posición 1 (20) que es desde donde se va a copiar
         *  Se declara el array de destino (datos)
         *  Se pega en la posición 2 del Array de destino
         *  Se declara cuantas posiciones del Array de origen se van a copiar
         */
        System.arraycopy(datos, 1, datos, 2, 4);

        // Ahora que el hueco está libre, metemos el nuevo valor
        datos[1] = nuevoValor;

        System.out.println(Arrays.toString(datos));
    }
}
