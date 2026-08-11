package mvc_sql.controllers;

import mvc_sql.models.DAOMateria;
import mvc_sql.models.Materia;
import java.util.List;

public class MateriaController {
    private final DAOMateria dao;
    
    // Recibe el DAO ya instanciado por constructor
    public MateriaController(DAOMateria dao) {
        this.dao = dao;
    }

    public void crearMateria(String nombreMateria) {
        // Usamos el constructor que recibe solo el nombre (el código es autoincremental)
        Materia mat = new Materia(nombreMateria);
        dao.create(mat);
    }

    public List<Materia> listarMaterias() {
        return dao.findAll();
    }

    public Materia buscarMateria(int codigo) {
        return dao.findById(codigo);
    }

    public void actualizarMateria(Materia mat) {
        dao.update(mat);
    }

    public void eliminarMateria(int codigo) {
        dao.delete(codigo);
    }
}