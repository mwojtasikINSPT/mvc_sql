package mvc_sql;

import mvc_sql.views.EstudianteView;
import mvc_sql.views.MateriaView;
import java.util.Scanner;
import mvc_sql.utils.ConsoleUtils;

public class Main {

    public static void main(String[] args) {
        // Única instancia de Scanner para toda la aplicación
        Scanner scanner = new Scanner(System.in);
        int opcion;

        ConsoleUtils.imprimirTitulo("Bienvenido al Sistema de Gestión");

        do {
            ConsoleUtils.mostrarMenu(
                "Menú Principal",
                "Gestionar Estudiantes",
                "Gestionar Materias"
            );

            opcion = ConsoleUtils.leerEntero(scanner, "Ingrese una opción: ");

            switch (opcion) {
                case 1 -> EstudianteView.iniciarMenuEstudiantes(scanner);
                case 2 -> MateriaView.iniciarMenuMaterias(scanner);
                case 0 -> System.out.println("Cerrando sesión. ¡Que tenga un excelente día!");
                default -> System.out.println("Opción no reconocida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
