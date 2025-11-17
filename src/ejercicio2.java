import java.util.Scanner;

public class ejercicio2 {

    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== EJERCICIO 2: MENÚ =====");
        System.out.println("1. Saludar");
        System.out.println("2. Despedirse");
        System.out.print("Seleccione una opción: ");

        try {
            int op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1:
                    System.out.println("Hola! ");
                    break;
                case 2:
                    System.out.println("Adiós! ");
                    break;
                default:
                    System.out.println("Opción no válida ");
            }

        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un número.");
        }
    }
}
