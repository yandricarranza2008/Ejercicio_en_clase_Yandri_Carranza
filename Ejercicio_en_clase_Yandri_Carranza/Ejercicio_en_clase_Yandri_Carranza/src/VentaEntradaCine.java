import Metodos.metodo;

public class VentaEntradaCine {

    public static void main(String[] args) {
        metodo.mostrarTitulo();

        String nombre = metodo.leerNombre();
        int entradas = metodo.leerEntradas();
        double precio = metodo.leerPrecio();

        double subtotal = metodo.calcularSubtotal(entradas, precio);
        double descuento = metodo.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = metodo.calcularPuntos(total);

        metodo.mostrarTicket(nombre, subtotal, descuento, total, puntos);
    }
}