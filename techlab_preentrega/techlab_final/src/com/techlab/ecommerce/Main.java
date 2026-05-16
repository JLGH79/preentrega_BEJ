package com.techlab.ecommerce;

import com.techlab.ecommerce.service.ProductoService;
import com.techlab.ecommerce.ui.MenuProducto;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ProductoService service = new ProductoService();
        Scanner sc = new Scanner(System.in);

        MenuProducto menu = new MenuProducto(sc, service);

        int opcion;

        do {

            menu.mostrarMenu();
            opcion = menu.leerOpcion();

            try {

                switch (opcion) {

                    case 1 -> menu.agregarProducto();

                    case 2 -> menu.listarProductos();

                    case 3 -> menu.buscarProducto();

                    case 4 -> menu.actualizarProducto();

                    case 5 -> menu.eliminarProducto();

                    case 6 -> menu.crearPedido();

                    case 7 -> menu.listarPedidos();

                    case 8 -> System.out.println("Saliendo del sistema...");

                    default -> System.out.println("Opcion invalida.");

                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            }

            System.out.println();

        } while (opcion != 8);

        sc.close();
    }
}
