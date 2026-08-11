package mvc_sql;

import java.time.LocalDate;
import mvc_sql.models.DAOEstudiante;
import mvc_sql.models.Estudiante;
import java.util.List;
import mvc_sql.models.DAOMateria;
import mvc_sql.models.Materia;

public class Main {

    public static void main(String[] args) {

        // ---------------------------------------------------------
        // ESTUDIANTES
        //----------------------------------------------------------
        // 1. Instancio el DAO de Estudiantes
        DAOEstudiante estudianteDAO = new DAOEstudiante();

        // ---------------------------------------------------------
        // Leo todos los estudiantes (findAll)
        // ---------------------------------------------------------
        System.out.println("--- LISTADO DE ESTUDIANTES EN LA BASE DE DATOS ---");

        // Llamo al método y guardo el resultado en una lista
        List<Estudiante> lista = estudianteDAO.findAll();

        // Recorro la lista y muestro cada estudiante
        for (Estudiante est : lista) {
            System.out.println(est.toString());
        }

        // ---------------------------------------------------------
        // Insertar un nuevo estudiante (create)
        // ---------------------------------------------------------
        /* 
        System.out.println("\n--- AGREGANDO UN NUEVO ESTUDIANTE ---");
        
        // Uso el constructor sin "legajo", ya que SQL lo genera solo
        Estudiante alumnoNuevo = new Estudiante(40111333, "Copito", "Wojtasik", LocalDate.of(2019, 7, 06));
        
        estudianteDAO.create(alumnoNuevo);
        System.out.println("Estudiante enviado a la base de datos.");     
         */
        // ---------------------------------------------------------
        // Busco un estudiante por su legajo (findById)
        // ---------------------------------------------------------
        System.out.println("\n--- BUSCANDO ESTUDIANTE POR ID ---");

        // Defino el legajo que quiero buscar
        int legajoABuscar = 1011; // Mas adelante, pido al usuario

        // Llamo a mi método findById y le paso el número
        Estudiante estudianteBuscado = estudianteDAO.findById(legajoABuscar);

        // Verifico si me devolvió un estudiante o si me devolvió null (no lo encontró)
        if (estudianteBuscado != null) {
            System.out.println("Se encontró al estudiante: " + estudianteBuscado.toString());
        } else {
            System.out.println("No se encontró a ningún estudiante con el legajo " + legajoABuscar);
        }

        // ---------------------------------------------------------
        // Actualizo los datos de un estudiante (update)
        // ---------------------------------------------------------
        System.out.println("\n--- ACTUALIZANDO UN ESTUDIANTE ---");

        // Busco al estudiante que quiero modificar usando el método que armé antes.
        int legajoAModificar = 1008;
        Estudiante estudianteAActualizar = estudianteDAO.findById(legajoAModificar);

        // Verifico que el estudiante realmente exista antes de intentar modificarlo.
        if (estudianteAActualizar != null) {
            // Le cambio algún dato usando mis setters. Por ejemplo, el nombre y el apellido.
            estudianteAActualizar.setNombre("Nacho");
            estudianteAActualizar.setApellido("Chad");
            estudianteAActualizar.setFecNac(LocalDate.of(2021, 8, 7));

            // Llamo a mi método update y le paso el objeto con los datos modificados.
            estudianteDAO.update(estudianteAActualizar);
            System.out.println("Se actualizaron los datos del estudiante con legajo " + legajoAModificar);

            // Lo vuelvo a buscar en la base de datos y lo imprimo para confirmar que los cambios se guardaron de verdad.
            Estudiante estudianteConfirmado = estudianteDAO.findById(legajoAModificar);
            System.out.println("Nuevos datos en la BD: " + estudianteConfirmado.toString());

        } else {
            System.out.println("No se pudo actualizar porque no se encontró el legajo.");
        }

        // ---------------------------------------------------------
        // Elimino un estudiante (delete)
        // ---------------------------------------------------------
        System.out.println("\n--- ELIMINANDO UN ESTUDIANTE ---");

        // Defino el legajo del estudiante que quiero borrar de la base de datos.
        int legajoAEliminar = 1009;

        // Primero, busco al estudiante con mi método findById para mostrar sus datos antes de borrarlo.
        Estudiante estudianteABorrar = estudianteDAO.findById(legajoAEliminar);

        // Verifico si el estudiante realmente existe.
        if (estudianteABorrar != null) {

            // Muestro los datos del estudiante que se va a eliminar.
            System.out.println("Se procederá a eliminar el siguiente registro: ");
            System.out.println(estudianteABorrar.toString());

            // Ejecuto mi método delete.
            estudianteDAO.delete(legajoAEliminar);
            System.out.println("El registro fue eliminado exitosamente.");

        } else {
            // Si el findById me devolvió null, aviso que no se puede borrar lo que no existe.
            System.out.println("No se puede proceder: No se encontró ningún registro con el legajo " + legajoAEliminar);
        }

        // ---------------------------------------------------------
        // MATERIAS
        //----------------------------------------------------------
        
        //Instancio mi DAO de materias para poder usar sus métodos.
        DAOMateria materiaDAO = new DAOMateria();

        // ---------------------------------------------------------
        // Creo una nueva materia (create)
        // ---------------------------------------------------------
        /*
        System.out.println("\n--- CREANDO UNA NUEVA MATERIA ---");

                // Creo un objeto Materia nuevo pasándole solo el nombre (el código es autoincremental).
        Materia nuevaMateria = new Materia("Programación II");

        // Llamo a mi método create y le paso el objeto.
        materiaDAO.create(nuevaMateria);
        System.out.println("Se envió la orden para registrar la materia: " + nuevaMateria.getNombreMateria());
         */
        // ---------------------------------------------------------
        // Listar todas las materias (findAll)
        // ---------------------------------------------------------
        System.out.println("\n--- LISTADO DE MATERIAS ---");

        // Llamo a mi método findAll para obtener la colección completa.
        List<Materia> listadoMaterias = materiaDAO.findAll();

        // Recorro la lista e imprimo cada elemento de forma impersonal.
        for (Materia m : listadoMaterias) {
            System.out.println(m.toString());
        }
        
        // ---------------------------------------------------------
        // Buscar una materia por ID/Código (findById)
        // ---------------------------------------------------------
        System.out.println("\n--- BUSCANDO MATERIA POR CÓDIGO ---");
        
        // Defino el código de la materia que quiero buscar.
        int codigoABuscar = 4; 
        
        // Llamo a mi método findById.
        Materia materiaConsultada = materiaDAO.findById(codigoABuscar);
        
        // Verifico de forma impersonal si la materia fue encontrada.
        if (materiaConsultada != null) {
            System.out.println("Materia encontrada: " + materiaConsultada.toString());
        } else {
            System.out.println("No se encontró ninguna materia con el código " + codigoABuscar);
        }
        
        // ---------------------------------------------------------
        // Actualizar una materia (update)
        // ---------------------------------------------------------
        System.out.println("\n--- ACTUALIZANDO UNA MATERIA ---");
        
        // Busco la materia que quiero modificar por su código.
        int codigoAModificar = 6; 
        Materia materiaAActualizar = materiaDAO.findById(codigoAModificar);
        
        // Verifico que la materia realmente exista.
        if (materiaAActualizar != null) {
            
            // Le cambio el nombre usando el setter.
            materiaAActualizar.setNombreMateria("Arquitectura de Software");
            
            // Llamo a mi método update pasándole el objeto modificado.
            materiaDAO.update(materiaAActualizar);
            System.out.println("Se actualizaron los datos de la materia con código " + codigoAModificar);
            
            // La vuelvo a buscar para confirmar los cambios de forma impersonal.
            Materia materiaConfirmada = materiaDAO.findById(codigoAModificar);
            System.out.println("Nuevos datos en la BD: " + materiaConfirmada.toString());
            
        } else {
            System.out.println("No se pudo actualizar porque no se encontró el código de la materia.");
        }
        
        // ---------------------------------------------------------
        // Eliminar una materia (delete)
        // ---------------------------------------------------------
        System.out.println("\n--- ELIMINANDO UNA MATERIA ---");
        
        // Defino el código de la materia que quiero borrar.
        int codigoAEliminar = 9; 
        
        // Primero, busco la materia para poder mostrar sus datos antes de borrarla.
        Materia materiaABorrar = materiaDAO.findById(codigoAEliminar);
        
        // Verifico si la materia realmente existe en la base de datos.
        if (materiaABorrar != null) {
            
            // Muestro de forma impersonal los datos de la materia que se va a eliminar.
            System.out.println("Se procederá a eliminar el siguiente registro:");
            System.out.println(materiaABorrar.toString());
            
            // Ejecuto mi método delete.
            materiaDAO.delete(codigoAEliminar);
            System.out.println("El registro fue eliminado exitosamente.");
            
        } else {
            // Si no se encontró el registro, aviso de forma impersonal.
            System.out.println("No se puede proceder: No se encontró ninguna materia con el código " + codigoAEliminar);
        }
        
    }
}
