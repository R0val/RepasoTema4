package tema4.operaciones;

import java.util.Arrays;

public class CopiaArrays {
    public static void main(String[] args) {
        int[]primos = { 1, 2, 3, 5, 7, 11, 13, 17, 19, 23 };
        int[]copia = new int[primos.length];

        System.arraycopy(primos, 1, copia, 3, 6);

        System.out.println(Arrays.toString(primos));
        System.out.println(Arrays.toString(copia));
    }
}
