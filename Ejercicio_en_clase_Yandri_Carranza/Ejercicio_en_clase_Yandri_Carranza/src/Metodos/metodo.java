package Metodos;

import java.util.Scanner;

public class metodo {

    static Scanner teclado = new Scanner(System.in);

    public static void mostrarTitulo() {
        System.out.println("==================");
        System.out.println("CINE ESPE - TICKET");
        System.out.println("==================");
    }

    public static String leerNombre() {
        System.out.print("Nombre del cliente: ");
        return teclado.nextLine();
    }

    public static int leerEntradas() {
        System.out.print("Cantidad de entradas: ");
        int entradas = teclado.nextInt();
        teclado.nextLine();
        return entradas;
    }

    public static double leerPrecio() {
        System.out.print("Precio de cada entrada: ");
        double precio = teclado.nextDouble();
        teclado.nextLine(); 
        return precio;
    }

    public static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    public static boolean tieneDescuento(int entradas) {
        if (entradas >= 5) {
            return true;
        } else {
            return false;
        }
    }

    public static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        } else {
            return 0;
        }
    }

    public static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    public static void mostrarTicket(String nombre, double subtotal, double descuento, double total, int puntos) {
        System.out.println("------------------");
        System.out.println("Cliente: " + nombre);
        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("Descuento: $" + String.format("%.2f", descuento));
        System.out.println("Total: $" + String.format("%.2f", total));
        System.out.println("Puntos: " + puntos);
        System.out.println("------------------");
    }
}