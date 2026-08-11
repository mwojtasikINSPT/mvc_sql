package mvc_sql.controllers;

import mvc_sql.models.DAOEstudiante;
import mvc_sql.models.Estudiante;
import java.time.LocalDate;
import java.util.List;

public class EstudianteController {
    private final DAOEstudiante dao;

    // Recibe el DAO ya instanciado por constructor
    public EstudianteController(DAOEstudiante dao) {
        this.dao = dao;
    }
    
    public void crearEstudiante(int dni, String nombre, String apellido, LocalDate fecNac) {
        Estudiante est = new Estudiante(dni, nombre, apellido, fecNac);
        dao.create(est);
    }

    public List<Estudiante> listarEstudiantes() {
        return dao.findAll();
    }

    public Estudiante buscarEstudiante(int id) {
        return dao.findById(id);
    }

    public void actualizarEstudiante(Estudiante est) {
        dao.update(est);
    }

    public void eliminarEstudiante(int id) {
        dao.delete(id);
    }

    public Estudiante buscarPorDni(int dni) {
        return dao.buscarPorDni(dni);
    }
}