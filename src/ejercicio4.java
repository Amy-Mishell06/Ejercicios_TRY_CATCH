import java.util.Scanner;

public class ejercicio4 {

    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== EJERCICIO 4: VALIDAR PAGO =====");
        System.out.print("Ingrese el valor del pago: ");

        try {
            double pago = Double.parseDouble(sc.nextLine());

            if (pago < 0) {
                throw new PagoInvalidoException("El pago no puede ser negativo.");
            }
            if (pago == 0) {
                throw new PagoInvalidoException("El pago no puede ser 0.");
            }
            if (pago > 5000) {
                throw new PagoInvalidoException("El pago no puede superar los $5000.");
            }

            System.out.println("Pago registrado correctamente: $" + pago);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        } catch (PagoInvalidoException e) {
            System.out.println("Pago inválido: " + e.getMessage());
        }
    }
}

