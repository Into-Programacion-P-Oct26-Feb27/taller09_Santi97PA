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
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio;
        double diferencia;

        String mensajeFinal = "";

        // Se ingresan y suman los números
        for (int i = 0; i < numeros.length; i++) {

            System.out.printf("Ingrese un número: ");
            numeros[i] = entrada.nextDouble();

            suma = suma + numeros[i];
        }

        // Se obtiene el promedio
        promedio = suma / numeros.length;

        // Se calcula la diferencia y se genera el reporte
        for (int i = 0; i < numeros.length; i++) {

            diferencia = numeros[i] - promedio;

            mensajeFinal = String.format("%sNúmero: %.2f - Diferencia: %.2f\n",
                    mensajeFinal,
                    numeros[i],
                    diferencia);
        }

        System.out.printf("Promedio: %.2f\n", promedio);
        System.out.printf("%s\n", mensajeFinal);

    }

}
