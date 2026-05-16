package com.techlab.ecommerce.ui;

import com.techlab.ecommerce.exception.StockInsuficienteException;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.pedido.LineaPedido;
import com.techlab.ecommerce.pedido.Pedido;
import com.techlab.ecommerce.service.ProductoService;
import com.techlab.ecommerce.util.Validador;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuProducto {

    private final Scanner sc;
    private final ProductoService service;

    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public MenuProducto(Scanner sc, ProductoService service) {

        this.sc = sc;
        this.service = service;

    }

    public void mostrarMenu() {

System.out.println("\n");
System.out.println("==================================================");
System.out.println("            SISTEMA DE GESTION DE PRODUCTOS");
System.out.println("==================================================");
System.out.println(" [1] Agregar producto");
System.out.println(" [2] Listar productos");
System.out.println(" [3] Buscar producto");
System.out.println(" [4] Actualizar producto");
System.out.println(" [5] Eliminar producto");
System.out.println(" [6] Crear pedido");
System.out.println(" [7] Listar pedidos");
System.out.println(" [8] Salir");
System.out.println("==================================================");
System.out.println();

    }   

    public int leerOpcion() {
        return Validador.leerEntero(sc, "Seleccione una de las opciones: ");
    }

    public void agregarProducto() {

        System.out.println("--- Agregar producto ---");

        String nombre = Validador.leerTexto(sc, "Nombre: ");
        double precio = Validador.leerDouble(sc, "Precio: ");
        int stock = Validador.leerEntero(sc, "Stock: ");
        String categoria = Validador.leerTexto(sc, "Categoria: ");

        Producto producto = new Producto(nombre, precio, stock, categoria);

        service.guardar(producto);

        System.out.println("Producto agregado correctamente.");

    }

    public void listarProductos() {

        List<Producto> productos = service.listarTodos();

        if (productos.isEmpty()) {

            System.out.println("No hay productos.");
            return;

        }

        System.out.println("--- Lista de productos ---");

        for (Producto p : productos) {
            System.out.println(p);
        }

    }

    public void buscarProducto() {

        int id = Validador.leerEntero(sc, "Ingrese ID: ");

        Producto producto = service.obtenerPorId(id);

        System.out.println(producto);

    }

    public void actualizarProducto() {

        int id = Validador.leerEntero(sc, "Ingrese ID del producto: ");

        String nombre = Validador.leerTexto(sc, "Nuevo nombre: ");
        double precio = Validador.leerDouble(sc, "Nuevo precio: ");
        int stock = Validador.leerEntero(sc, "Nuevo stock: ");
        String categoria = Validador.leerTexto(sc, "Nueva categoría: ");

        Producto datos = new Producto(nombre, precio, stock, categoria);

        service.actualizar(id, datos);

        System.out.println("Producto actualizado.");

    }

    public void eliminarProducto() {

        int id = Validador.leerEntero(sc, "Ingrese ID del producto: ");

        service.eliminar(id);

        System.out.println("Producto eliminado.");

    }

    public void crearPedido() {

        Pedido pedido = new Pedido();

        listarProductos();

        int cantidadProductos = Validador.leerEntero(sc,
                "¿Cuantos productos desea agregar al pedido?: ");

        for (int i = 0; i < cantidadProductos; i++) {

            int idProducto = Validador.leerEntero(sc,
                    "Ingrese ID del producto: ");

            int cantidad = Validador.leerEntero(sc,
                    "Ingrese cantidad: ");

            Producto producto = service.obtenerPorId(idProducto);

            if (cantidad > producto.getStock()) {

                throw new StockInsuficienteException(
                        "Stock insuficiente para " + producto.getNombre());

            }

            producto.setStock(producto.getStock() - cantidad);

            LineaPedido linea = new LineaPedido(producto, cantidad);

            pedido.agregarLinea(linea);

        }

        pedidos.add(pedido);

        System.out.println("Pedido creado correctamente.");
        System.out.println("Total del pedido: $" + pedido.calcularTotal());

    }

    public void listarPedidos() {

        if (pedidos.isEmpty()) {

            System.out.println("No hay pedidos registrados.");
            return;

        }

        System.out.println("--- Pedidos realizados ---");

        for (Pedido pedido : pedidos) {

            System.out.println("Pedido N° " + pedido.getId());

            for (LineaPedido linea : pedido.getLineas()) {

                System.out.println(
                        linea.getProducto().getNombre()
                                + " x "
                                + linea.getCantidad()
                                + " - Subtotal: $"
                                + linea.calcularSubtotal());

            }

            System.out.println("TOTAL: $" + pedido.calcularTotal());
            System.out.println("--------------------------------");

        }

    }
}
