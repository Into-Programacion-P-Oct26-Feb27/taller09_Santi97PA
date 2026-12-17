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
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String[] productos = {"Café tradicional", "Café francés",
            "Café alemán"};
        double[] precios = {1.5, 2.1, 2.3};

        int opcion;
        int tazas;
        double valor;
        double total = 0;
        String continuar = "si";
        String mensajeFinal = "";

        while (continuar.equalsIgnoreCase("si")) {

            System.out.println("Seleccione el producto\n"
                    + "1 Café tradicional\n"
                    + "2 Café francés\n"
                    + "3 Café alemán");

            opcion = entrada.nextInt();

            System.out.println("Ingrese el número de tazas");
            tazas = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    valor = precios[0] * tazas;
                    break;
                case 2:
                    valor = precios[1] * tazas;
                    break;
                case 3:
                    valor = precios[2] * tazas;
                    break;
                default:
                    valor = 0;
                    System.out.println("Opción no válida");
                    break;
            }

            if (valor > 0) {

                total = total + valor;

                mensajeFinal = String.format("%s%s (%d t), "
                        + "valor a cancelar $%.2f\n",
                        mensajeFinal,
                        productos[opcion - 1],
                        tazas,
                        valor);
            }

            System.out.println("¿Desea comprar otro producto? (si/no)");
            continuar = entrada.nextLine();
        }

        System.out.printf("\nEl usuario ha comprado:\n\n"
                + "%s"
                + "\nTotal a pagar: $%.2f\n",
                mensajeFinal, total);
    }
}
