import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opc;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Ejercicio 1 (Precio + IVA)");
            System.out.println("2. Ejercicio 2 (Menú opción válida)");
            System.out.println("3. Ejercicio 3 (Clase Estudiante)");
            System.out.println("4. Ejercicio 4 (Pago inválido)");
            System.out.println("5. Salir");
            System.out.print("Seleccione: ");

            try {
                opc = Integer.parseInt(sc.nextLine());

                switch (opc) {
                    case 1 -> ejercicio1.ejecutar();
                    case 2 -> ejercicio2.ejecutar();
                    case 3 -> {
                        System.out.println("===== EJERCICIO 3: ESTUDIANTE =====");
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();

                        System.out.print("Edad: ");
                        int edad = Integer.parseInt(sc.nextLine());

                        try {
                            Estudiante est = new Estudiante(nom, edad);
                            System.out.println(est);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case 4 -> ejercicio4.ejecutar();
                    case 5 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
                opc = 0;
            }

        } while (opc != 5);
    }
}
