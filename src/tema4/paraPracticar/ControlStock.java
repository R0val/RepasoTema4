package tema4.paraPracticar;

import java.util.Random;
import java.util.Scanner;

public class ControlStock {
    public Scanner input = new Scanner(System.in);
    public Random aleatorio = new Random(60);
    public int rows;
    public int cols;

    public int setRows(){
        System.out.println("Introduzca la cantidad de productos:");
        rows = input.nextInt();
        return rows;
    }
    public int setCols(){
        System.out.println("Introduzca la cantidad de almacenes");
        cols = input.nextInt();
        return rows;
    }
    public int[][] setMatriz(int[][] matrizStock) {
        for (int columnas = 0; columnas < matrizStock.length; columnas++) {
            for (int filas = 0; filas < matrizStock[columnas].length; filas++){
                matrizStock[filas][columnas] = aleatorio.nextInt();
            }
        }
        return matrizStock;
    }

    public String getArticulo (int[][] matrizStock){
        String resultado;
        int stockTotal = 0;

        System.out.println("Introduzca el artículo que desea buscar [0, " + (matrizStock.length - 1) + "]:");
        int busqueda = input.nextInt();

        if (busqueda >= 0 && busqueda < matrizStock.length){
            for (int columnas = 0; columnas < matrizStock[busqueda].length; columnas++) {
                stockTotal += matrizStock[busqueda][columnas];
            }

            resultado = "Hay " + stockTotal + " unidades del artículo " + busqueda + " en los almacenes";
        }
        else
            resultado = "El artículo especificado no existe";

        return resultado;
    }

    public static void main(String[] args) throws Exception {
        ControlStock metodo = new ControlStock();
        int rows = metodo.setRows();
        int cols = metodo.setCols();
        int[][] matrizStock = new int[rows][cols];
        matrizStock = metodo.setMatriz(matrizStock);
        System.out.println(metodo.getArticulo(matrizStock));
    }
}
