package mvc_sql.models;

import java.util.List;
import mvc_sql.Conection.DBConection;
import java.sql.*;
import java.util.ArrayList;

public class DAOMateria implements GenericDAO<Materia, Integer>  {

    @Override
    public void create(Materia materia) {
        // Armo mi consulta SQL para insertar una nueva materia usando su nombre.
        String sql = "INSERT INTO materia (nombreMateria) VALUES (?)";
        
        // Abro la conexión y preparo la sentencia dentro de mi try-with-resources.
        try (Connection conn = DBConection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Asigno el nombre de la materia al signo de interrogación.
            stmt.setString(1, materia.getNombreMateria());
            
            // Ejecuto la inserción en la base de datos.
            stmt.executeUpdate();
            
        } catch (Exception e) {
            // Si algo falla, muestro un mensaje por consola.
            System.out.println("ERROR al registrar la materia: " + e.getMessage());
        }
    }

    @Override
    public List<Materia> findAll() {
        // Inicializo una lista vacía donde iré guardando las materias que encuentre.
        List<Materia> listaMaterias = new ArrayList<>();
        String sql = "SELECT * FROM materia";
        
        // Abro la conexión y ejecuto la consulta dentro de mi try-with-resources.
        try (Connection conn = DBConection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
             
            // Recorro fila por fila el resultado que me devolvió MySQL.
            while (rs.next()) {
                // Instancio la materia usando el constructor con código y nombre.
                Materia mat = new Materia(
                        rs.getInt("codigo"),
                        rs.getString("nombreMateria")
                );
                listaMaterias.add(mat);
            }
            
        } catch (Exception e) {
            // Si algo falla, muestro un mensaje por consola.
            System.out.println("ERROR al listar las materias: " + e.getMessage());
        }
        
        // Retorno la lista de materias.
        return listaMaterias;
    }

    @Override
    public Materia findById(Integer id) {
        // Inicializo mi variable en null por si no encuentro ningún registro.
        Materia materiaEncontrada = null;
        String sql = "SELECT * FROM materia WHERE codigo = ?";
        
        // Abro la conexión y preparo la consulta de forma segura.
        try (Connection conn = DBConection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Reemplazo el signo de interrogación por el código que recibo por parámetro.
            stmt.setInt(1, id);
            
            // Ejecuto la consulta y guardo el resultado en mi ResultSet.
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Si encuentro el registro, instancio la materia con sus datos.
                    materiaEncontrada = new Materia(
                            rs.getInt("codigo"),
                            rs.getString("nombreMateria")
                    );
                }
            }
            
        } catch (Exception e) {
            // Si algo falla, muestro un mensaje impersonal por consola.
            System.out.println("ERROR al buscar la materia por código: " + e.getMessage());
        }
        
        // Retorno la materia encontrada (o null si no existía).
        return materiaEncontrada;
    }

    @Override
    public void update(Materia materia) {
        // Armo mi consulta SQL para actualizar el nombre de la materia basándome en su código.
        String sql = "UPDATE materia SET nombreMateria = ? WHERE codigo = ?";
        
        // Abro la conexión y preparo la sentencia dentro de mi try-with-resources.
        try (Connection conn = DBConection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Asigno el nuevo nombre al primer signo de interrogación.
            stmt.setString(1, materia.getNombreMateria());
            
            // Asigno el código al segundo signo de interrogación (el del WHERE).
            stmt.setInt(2, materia.getCodigo());
            
            // Ejecuto la actualización en la base de datos.
            stmt.executeUpdate();
            
        } catch (Exception e) {
            // Si algo falla, muestro un mensaje por consola.
            System.out.println("ERROR al actualizar la materia: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        // Armo mi consulta SQL para eliminar un registro basándome en su código.
        String sql = "DELETE FROM materia WHERE codigo = ?";
        
        // Abro la conexión y preparo la sentencia dentro de mi try-with-resources.
        try (Connection conn = DBConection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Reemplazo el signo de interrogación por el código recibido por parámetro.
            stmt.setInt(1, id);
            
            // Ejecuto la eliminación en la base de datos.
            stmt.executeUpdate();
            
        } catch (Exception e) {
            // Si algo falla, muestro un mensaje por consola.
            System.out.println("ERROR al intentar eliminar la materia: " + e.getMessage());
        }
    }


}
