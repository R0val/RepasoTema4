package repasoTema4.solucionesEjercicios.matricesRegulares;

import java.util.Arrays;
import java.util.Random;

public class Temperaturas {
    public static void main(String[] args) {
        Random random = new Random();

        int[][] matriz = new int[3][4];
        for (int row = 0; row < matriz.length; row++){
            for (int col = 0; col < matriz[0].length; col++){
                matriz[row][col] = random.nextInt(40);
            }
        }

        for (int row = 0; row < matriz.length; row++){
            System.out.println(Arrays.toString(matriz[row]));
        }
        System.out.println();

        int minimo = Integer.MAX_VALUE;
        int maximo = Integer.MIN_VALUE;

        int aparicionesMinimo = 0;
        int aparicionesMaximo = 0;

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

        for (int row = 0;  row < matriz.length; row++){
            String ciudad = null;
            switch (row){
                case 0-> ciudad = "Madrid";
                case 1-> ciudad = "Barcelona";
                case 2-> ciudad = "Sevilla";
                case 3-> ciudad = "Oviedo";
            }
            for (int col = 0; col < matriz[0].length; col++){
                String mes = null;
                switch (col){
                    case 0-> mes = "enero";
                    case 1-> mes = "mayo";
                    case 2-> mes = "septiembre";
                }
                if (matriz[row][col] == maximo){
                    System.out.println("Temperatura máxima de: " + matriz[row][col] +
                            " ºC registrada en la ciudad: " + ciudad + " en el mes de: " + mes);
                    System.out.println("Esta temperatura se ha registrado un total de " +
                            aparicionesMaximo + " vez/veces");
                }
                if (matriz[row][col] == minimo){
                    System.out.println("Temperatura máxima de: " + matriz[row][col] +
                            " ºC registrada en la ciudad: " + ciudad + " en el mes de: " + mes);
                    System.out.println("Esta temperatura se ha registrado un total de " +
                            aparicionesMinimo + " vez/veces");
                }
            }
        }


    }
}
