/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] ventas = new int[5];
        String[] dias = {"Lunes", "Martes", "Miércoles",
            "Jueves", "Viernes"};

        String mensajeFinal = "";

        // Se ingresan las ventas de cada día
        for (int i = 0; i < ventas.length; i++) {

            System.out.printf("Ingrese las ventas del día %s: ",
                    dias[i]);
            ventas[i] = entrada.nextInt();
        }

        // Se genera el reporte final
        for (int i = 0; i < ventas.length; i++) {

            mensajeFinal = String.format("%s- %s $%d\n",
                    mensajeFinal,
                    dias[i],
                    ventas[i]);
        }

        System.out.printf("%s\n", mensajeFinal);

    }

}
