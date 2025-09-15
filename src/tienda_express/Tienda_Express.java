/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tienda_express;

/**
 *
 * @author USER
 */
import java.util.*;
public class Tienda_Express {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese el precio del producto: ");
                    double precio = sc.nextDouble();
                    agregarProducto(carrito, precio);
                }
                case 3 -> pagar(carrito, sc);
                case 4 -> System.out.println("Gracias por visitar Tienda Express.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 4);
    }

    static void mostrarMenu() {
        System.out.println("\n--- Menú Tienda Express ---");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static int leerOpcion(Scanner sc) {
        return sc.nextInt();
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado: $" + precio);
    }

    static double total(double base, double imp) {
        return base + (base * imp);
    }

    static void confirmarCompra(String correo, double total) {
        if (correo.contains("@") && correo.contains(".")) {
            System.out.println("\n--- Confirmación de Compra ---");
            System.out.println("Correo: " + correo);
            System.out.println("Total a pagar: $" + total);
            System.out.println("¡Gracias por su compra!");
        } else {
            System.out.println("Correo inválido. No se pudo procesar la compra.");
        }
    }

    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío.");
            return;
        }

        double suma = 0;
        for (double p : carrito) {
            suma += p;
        }

        double totalFinal = total(suma, 0.16); // 16% IVA
        System.out.println("Subtotal: $" + suma);
        System.out.println("IVA (16%): $" + (suma * 0.16));
        System.out.println("Total: $" + totalFinal);

        System.out.print("Ingrese su correo para confirmar la compra: ");
        String correo = sc.next();
        confirmarCompra(correo, totalFinal);

        carrito.clear(); // vaciar carrito
        
    }
    
}
