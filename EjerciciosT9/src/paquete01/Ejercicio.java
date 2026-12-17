/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        System.out.println("¿Cuántas marcas desea ingresar?");
        int numero = entrada.nextInt();
        entrada.nextLine();

        String[] marcas = new String[numero];
        String mensajeFinal = "";

        for (int i = 0; i < marcas.length; i++) {
            System.out.println("Ingrese una marca:");
            String marca = entrada.nextLine();
            char letra = marca.charAt(0);

            if (letra == 'A' || letra == 'C' || letra == 'T') {
                System.out.println("Esa marca no se contabiliza");
                i--;
            } else {
                marcas[i] = marca;
            }
        }

        for (int i = 0; i < marcas.length; i++) {
            mensajeFinal = String.format("%sMarca: %s\n",
                    mensajeFinal, marcas[i]);
        }

        System.out.printf("%s\n", mensajeFinal);
    
}       
    
}
