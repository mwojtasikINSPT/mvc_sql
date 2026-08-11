package mvc_sql.views;

import mvc_sql.controllers.EstudianteController;
import mvc_sql.models.Estudiante;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import mvc_sql.Conection.DBConection;
import mvc_sql.models.DAOEstudiante;
import mvc_sql.utils.ConsoleUtils;

public class EstudianteView {

    private static final EstudianteController controller = new EstudianteController(new DAOEstudiante(DBConection.getConnection()));

    public static void iniciarMenuEstudiantes(Scanner scanner) {
        int opcion;

        do {
            ConsoleUtils.mostrarMenu(
                    "Gestión de Estudiantes",
                    "Registrar nuevo estudiante",
                    "Listar todos los estudiantes",
                    "Buscar estudiante por ID/Legajo",
                    "Actualizar estudiante",
                    "Eliminar estudiante");

            // Usamos ConsoleUtils para evitar que explote si ingresan letras
            opcion = ConsoleUtils.leerEntero(scanner, "Ingrese una opción: ");

            switch (opcion) {
                case 1:
                    ConsoleUtils.mostrarSubtitulo("Registrar estudiante");
                    int dni = ConsoleUtils.leerEntero(scanner, "Ingrese DNI: ");

                    if (controller.buscarPorDni(dni) != null) {
                        System.out.println("ERROR: Ya existe un estudiante con ese DNI.");
                        return;
                    }

                    System.out.print("Ingrese Nombre: ");
                    String nombre = scanner.next();

                    System.out.print("Ingrese Apellido: ");
                    String apellido = scanner.next();

                    // Limpio el búfer antes de pedir texto multilínea o cadenas con espacios 
                    scanner.nextLine();

                    // Uso el validador seguro de fechas
                    LocalDate fecNac = ConsoleUtils.leerFecha(scanner, "Ingrese Fecha de Nacimiento");

                    controller.crearEstudiante(dni, nombre, apellido, fecNac);
                    System.out.println("¡Estudiante registrado con éxito!");
                    break;

                case 2:
                    ConsoleUtils.mostrarSubtitulo("Listado de estudiantes");
                    List<Estudiante> listado = controller.listarEstudiantes();
                    for (Estudiante e : listado) {
                        System.out.println(e.toString());
                    }
                    break;

                case 3:
                    ConsoleUtils.mostrarSubtitulo("Buscar estudiante");
                    int idBuscado = ConsoleUtils.leerEntero(scanner, "Ingrese el ID o Legajo a buscar: ");
                    Estudiante encontrado = controller.buscarEstudiante(idBuscado);

                    if (encontrado != null) {
                        System.out.println("Encontrado: " + encontrado.toString());
                    } else {
                        System.out.println("No se encontró ningún registro con ese identificador.");
                    }
                    break;

                case 4:
                    ConsoleUtils.mostrarSubtitulo("Actualizar estudiante");
                    int idMod = ConsoleUtils.leerEntero(scanner, "Ingrese el ID o Legajo del estudiante a modificar: ");
                    Estudiante aModificar = controller.buscarEstudiante(idMod);

                    if (aModificar != null) {
                        System.out.println("Registro actual: " + aModificar.toString());

                        System.out.print("Nuevo Nombre: ");
                        aModificar.setNombre(scanner.next());

                        System.out.print("Nuevo Apellido: ");
                        aModificar.setApellido(scanner.next());

                        controller.actualizarEstudiante(aModificar);
                        System.out.println("¡Actualización realizada con éxito!");
                    } else {
                        System.out.println("No se encontró el registro para actualizar.");
                    }
                    break;

                case 5:
                    ConsoleUtils.mostrarSubtitulo("Eliminar estudiante");
                    int idDel = ConsoleUtils.leerEntero(scanner, "Ingrese el ID o Legajo a eliminar: ");
                    Estudiante aBorrar = controller.buscarEstudiante(idDel);

                    if (aBorrar != null) {
                        System.out.println("Se eliminará el siguiente registro:");
                        System.out.println(aBorrar.toString());

                        controller.eliminarEstudiante(idDel);
                        System.out.println("¡Registro eliminado con éxito!");
                    } else {
                        System.out.println("No se encontró el registro para eliminar.");
                    }
                    break;

                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 0);
    }
}
