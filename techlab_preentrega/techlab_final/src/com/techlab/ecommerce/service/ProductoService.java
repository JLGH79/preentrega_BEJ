package com.techlab.ecommerce.service;

import com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import com.techlab.ecommerce.model.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoService {

    private List<Producto> productos = new ArrayList<>();

    private static int contadorId = 1;

    public Producto guardar(Producto producto) {

        producto.setId(contadorId++);
        productos.add(producto);

        return producto;
    }

    public List<Producto> listarTodos() {
        return productos;
    }

    public Producto obtenerPorId(int id) {

        for (Producto p : productos) {

            if (p.getId() == id) {
                return p;
            }

        }

        throw new ProductoNoEncontradoException("Producto no encontrado.");
    }

    public Producto actualizar(int id, Producto datos) {

        Producto producto = obtenerPorId(id);

        producto.setNombre(datos.getNombre());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setCategoria(datos.getCategoria());

        return producto;
    }

    public void eliminar(int id) {

        Producto producto = obtenerPorId(id);
        productos.remove(producto);

    }
}
