package run;

import entities.Comida;
import entities.Electronico;
import entities.Inventario;
import entities.Ropa;

import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final Inventario<Ropa> inventarioRopa = new Inventario<>();
    private final Inventario<Comida> inventarioComida = new Inventario<>();
    private final Inventario<Electronico> inventarioElectronicos = new Inventario<>();

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("===================================");
            System.out.println(" Bienvenido al sistema de inventario");
            System.out.println("===================================");
            System.out.println("1. Gestionar Ropa");
            System.out.println("2. Gestionar Comida");
            System.out.println("3. Gestionar Electrónicos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> gestionarRopa();
                case 2 -> gestionarComida();
                case 3 -> gestionarElectronicos();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }

            System.out.println();
        } while (opcion != 0);
    }

    // --------- SUBMENÚ ROPA ---------
    private void gestionarRopa() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Ropa ---");
            System.out.println("1. Agregar prenda");
            System.out.println("2. Listar prendas");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> agregarRopa();
                case 2 -> inventarioRopa.listarProductos();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private void agregarRopa() {
        System.out.print("Nombre de la prenda: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = leerDouble();

        Ropa ropa = new Ropa(nombre, precio);
        inventarioRopa.agregarProducto(ropa);

        System.out.println("Prenda agregada correctamente.");
    }

    // --------- SUBMENÚ COMIDA ---------
    private void gestionarComida() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Comida ---");
            System.out.println("1. Agregar alimento");
            System.out.println("2. Listar alimentos");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> agregarComida();
                case 2 -> inventarioComida.listarProductos();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private void agregarComida() {
        System.out.print("Nombre del alimento: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = leerDouble();


        Comida comida = new Comida(nombre, precio);
        inventarioComida.agregarProducto(comida);

        System.out.println("Alimento agregado correctamente.");
    }


    private void gestionarElectronicos() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Electrónicos ---");
            System.out.println("1. Agregar electrónico");
            System.out.println("2. Listar electrónicos");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> agregarElectronico();
                case 2 -> inventarioElectronicos.listarProductos();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private void agregarElectronico() {
        System.out.print("Nombre del producto electrónico: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = leerDouble();

        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        System.out.print("Existencias (cantidad en stock): ");
        int existencias = leerEntero();

        Electronico electronico = new Electronico(nombre, existencias, marca, precio);
        inventarioElectronicos.agregarProducto(electronico);

        System.out.println("Producto electrónico agregado correctamente.");
    }


    private int leerEntero() {
        while (true) {
            String linea = scanner.nextLine();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número entero: ");
            }
        }
    }

    private double leerDouble() {
        while (true) {
            String linea = scanner.nextLine();
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número válido: ");
            }
        }
    }
}
