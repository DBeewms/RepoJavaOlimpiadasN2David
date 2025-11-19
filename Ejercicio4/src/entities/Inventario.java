package entities;

import java.util.ArrayList;
import java.util.List;

public class Inventario<T extends Producto> {

    private List<T> productos = new ArrayList<>();

    // Agregar Productos
    public void agregarProducto(T producto) {
        productos.add(producto);
    }

    // Listar productos
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }

        for (T producto : productos) {
            System.out.println(producto.getNombre() + " - $" + producto.getPrecio());
        }
    }
}
