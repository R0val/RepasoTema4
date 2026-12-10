package tema4.operaciones;

import java.util.Arrays;

public class Burbuja {
    public static void main(String[] args) {
        int[] sueldos = { 1200, 750, 820, 550, 490 };
        int aux;

        for (int k = 0; k < sueldos.length; k++){
            for (int f = 0; f < sueldos.length - k - 1; f++){
                if (sueldos[f] > sueldos[f + 1]){
                    aux = sueldos[f];
                    sueldos[f] = sueldos[f + 1];
                    sueldos[f + 1] = aux;
                }
            }
        }

        System.out.println(Arrays.toString(sueldos));
        System.out.println("El mayor sueldo de todos es: " +  sueldos[sueldos.length - 1]);
    }
}
