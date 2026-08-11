package mvc_sql.views;

import mvc_sql.controllers.MateriaController;
import mvc_sql.models.Materia;
import java.util.List;
import java.util.Scanner;
import mvc_sql.Conection.DBConection;
import mvc_sql.models.DAOMateria;
import mvc_sql.utils.ConsoleUtils;

public class MateriaView {
    private static final MateriaController controller = new MateriaController(new DAOMateria(DBConection.getConnection()));

    public static void iniciarMenuMaterias(Scanner scanner) {
        int opcion;

        do {
            ConsoleUtils.mostrarMenu(
                    "Gestión de Materias", 
                    "Registrar nueva materia",
                    "Listar todas las materias",
                    "Buscar materia por código",
                    "Actualizar materia",
                    "Eliminar materia"
                    );
            
            opcion = ConsoleUtils.leerEntero(scanner, "Ingrese una opción: ");

            switch (opcion) {
                case 1:
                    ConsoleUtils.mostrarSubtitulo("Registrar Materia");
                    System.out.print("Ingrese el nombre de la materia: ");
                    scanner.nextLine(); // Limpiar buffer
                    String nombreMateria = scanner.nextLine();
                    
                    controller.crearMateria(nombreMateria);
                    System.out.println("¡Materia registrada con éxito!");
                    break;
                    
                case 2:
                    ConsoleUtils.mostrarSubtitulo("Listado de Materias");
                    List<Materia> listado = controller.listarMaterias();
                    for (Materia m : listado) {
                        System.out.println(m.toString());
                    }
                    break;
                    
                case 3:
                    ConsoleUtils.mostrarSubtitulo("Buscar Materia");
                    int codigoBuscado = ConsoleUtils.leerEntero(scanner, "Ingrese el código de la materia a buscar:");
                    Materia encontrada = controller.buscarMateria(codigoBuscado);
                    
                    if (encontrada != null) {
                        System.out.println("Encontrada: " + encontrada.toString());
                    } else {
                        System.out.println("No se encontró ninguna materia con el código " + codigoBuscado);
                    }
                    break;
                    
                case 4:
                    ConsoleUtils.mostrarSubtitulo("Actualizar Materia");
                    int codigoMod = ConsoleUtils.leerEntero(scanner,"Ingrese el código de la materia a modificar: " );
                    Materia aModificar = controller.buscarMateria(codigoMod);
                    
                    if (aModificar != null) {
                        System.out.println("Registro actual: " + aModificar.toString());
                        
                        System.out.print("Ingrese el nuevo nombre de la materia: ");
                        scanner.nextLine(); // Limpiar buffer
                        String nuevoNombre = scanner.nextLine();
                        aModificar.setNombreMateria(nuevoNombre);
                        
                        controller.actualizarMateria(aModificar);
                        System.out.println("¡Actualización realizada con éxito!");
                    } else {
                        System.out.println("No se encontró el registro para actualizar.");
                    }
                    break;
                    
                case 5:
                    ConsoleUtils.mostrarSubtitulo("Eliminar Materia");
                    int codigoDel = ConsoleUtils.leerEntero(scanner,"Ingrese el código de la materia a eliminar: " );
                    Materia aBorrar = controller.buscarMateria(codigoDel);
                    
                    if (aBorrar != null) {
                        System.out.println("Se eliminará el siguiente registro:");
                        System.out.println(aBorrar.toString());
                        
                        controller.eliminarMateria(codigoDel);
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