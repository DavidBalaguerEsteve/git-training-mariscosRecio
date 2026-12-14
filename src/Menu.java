import java.util.Scanner;

public class Menu {

    public static void mostrarMenu() {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("========================");
            System.out.println("    TEAM GENERATOR     ");
            System.out.println("========================");
            System.out.println("Equipo: Mariscos Recio");
            System.out.println("------------------------");
            System.out.println();
            System.out.println("1. Ver miembros");
            System.out.println("2. Ver tecnologías");
            System.out.println("3. Ver información del proyecto");
            System.out.println("0. Salir");
            System.out.println();

            System.out.print("Selecciona una opción: ");
            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    Main.verMiembros();
                    break;

                case 2:
                    MostrarTecnologias.mostrarTecnologias();
                    break;

                case 3:
                    InfoProyecto.mostrarInfo();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Elige una de las opciones del menú.");
            }

            System.out.println();

        } while (opcion != 0);
    }
}
