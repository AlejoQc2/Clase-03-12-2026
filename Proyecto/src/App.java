import java.util.Scanner;
import Biblioteca.biblioteca;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        biblioteca.mostrarTitulo();
        System.out.print("Ingrese el nombre del cliente que desea comprar: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese la cantidad que desea comprar de entradas: ");
        int entradas = sc.nextInt();
        System.out.print("Ingrese el precio de cada entrada: ");
        double precio = sc.nextDouble();
        double subtotal = biblioteca.calcularSubtotal(entradas, precio);
        double descuento = biblioteca.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = biblioteca.calcularPuntos(total);
        System.out.println("\n========== TICKET DE LA COMPRA ==========");
        biblioteca.mostrarTicket(nombre, subtotal, descuento, total, puntos);
    }
}