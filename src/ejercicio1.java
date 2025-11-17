import java.util.Scanner;

public class ejercicio1 {

    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== EJERCICIO 1: PRECIO + IVA =====");

        try {
            System.out.print("Ingrese el precio del producto: ");
            double precio = Double.parseDouble(sc.nextLine());

            double total = precio * 1.15;
            System.out.println("Precio con IVA (15%): " + total);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        }
    }
}
