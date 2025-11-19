package entities;

public class Electronico implements Producto{
    private String nombre;

    private int existencias;

    private String marca;

    private double precio;

    public Electronico(String nombre, int existencias, String marca, double p) {
        this.nombre = nombre;
        this.existencias = existencias;
        this.marca = marca;
        this.precio = p;
    }

    public Electronico() {

    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return precio;
    }

    public String getMarca() {
        return marca;
    }

    @Override
    public String toString() {
        return "Electronico {" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", marca='" + marca + '\'' +
                '}';
    }





}
