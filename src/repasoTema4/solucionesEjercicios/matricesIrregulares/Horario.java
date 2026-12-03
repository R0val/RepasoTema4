package repasoTema4.solucionesEjercicios.matricesIrregulares;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Horario {
    public static void main (String[] args) {
        //variables útiles
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        //creación de la matriz
        String[][] horario = new String[5][];
        horario[0] = new String[4];
        horario[1] = new String[3];
        horario[2] = new String[5];
        horario[3] = new String[2];
        horario[4] = new String[1];

        //Creamos un horario random
        int modulos;
        for (int row = 0; row < horario.length; row++) {
            for (int col = 0; col < horario[row].length; col++) {
                modulos = random.nextInt(7);
                switch (modulos) {
                    case 0-> horario[row][col] = "BBDD";
                    case 1-> horario[row][col] = "Entornos";
                    case 2-> horario[row][col] = "IPE I";
                    case 3-> horario[row][col] = "Marcas";
                    case 4-> horario[row][col] = "Optativa";
                    case 5-> horario[row][col] = "Programación";
                    case 6-> horario[row][col] = "Sistemas";
                }
            }
        }

        //impresión del horario para verificar
        for (int row = 0; row < horario.length; row++) {
            System.out.println(Arrays.toString(horario[row]));
        }
        System.out.println();

        //Consulta del horario
        System.out.print("De qué día desea consultar el horario?");
        String dia =  sc.nextLine().toLowerCase();

        switch (dia) {
            case "lunes"->      System.out.println(Arrays.toString(horario[0]));
            case "martes"->     System.out.println(Arrays.toString(horario[1]));
            case "miercoles",
                 "miércoles"->  System.out.println(Arrays.toString(horario[2]));
            case "jueves"->     System.out.println(Arrays.toString(horario[3]));
            case "viernes"->    System.out.println(Arrays.toString(horario[4]));

            default->           System.out.println("Día de la semana no válido");
        }
    }
}
