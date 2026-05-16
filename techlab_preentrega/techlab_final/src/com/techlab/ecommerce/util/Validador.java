package com.techlab.ecommerce.util;

import java.util.Scanner;

public class Validador {

    public static int leerEntero(Scanner sc, String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Ingrese un numero válido.");

            }

        }

    }

    public static double leerDouble(Scanner sc, String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);
                return Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Ingrese un numero válido.");

            }

        }

    }

    public static String leerTexto(Scanner sc, String mensaje) {

        System.out.print(mensaje);
        return sc.nextLine();

    }
}
