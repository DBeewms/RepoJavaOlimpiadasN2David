package entities;

public class Comida implements Producto {

    private String nombre;
    private double precio;


    public Comida(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;

    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return precio;
    }



    @Override
    public String toString() {
        return "Comida{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
