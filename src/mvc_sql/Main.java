package mvc_sql;

import mvc_sql.views.EstudianteView;
import mvc_sql.views.MateriaView;
import java.util.Scanner;
import mvc_sql.Conection.DBConection;
import mvc_sql.utils.ConsoleUtils;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try (Connection conn = DBConection.getConnection()) {
            if (conn != null) {
                System.out.println("Conexión exitosa");
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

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
                case 1 ->
                    EstudianteView.iniciarMenuEstudiantes(scanner);
                case 2 ->
                    MateriaView.iniciarMenuMaterias(scanner);
                case 0 ->
                    System.out.println("Cerrando sesión. ¡Que tenga un excelente día!");
                default ->
                    System.out.println("Opción no reconocida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
