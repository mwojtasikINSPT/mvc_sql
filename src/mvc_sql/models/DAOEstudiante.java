package mvc_sql.models;

import java.util.List;
import java.sql.*;
import java.util.ArrayList;

public class DAOEstudiante implements GenericDAO<Estudiante, Integer> {

    private Connection conn;

    public DAOEstudiante(Connection conn) {
        this.conn = conn;
    }

@Override
    public void create(Estudiante est) {
        String sql = "INSERT INTO estudiante (dni, nombre, apellido, fecNac) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, est.getDni());
            stmt.setString(2, est.getNombre());
            stmt.setString(3, est.getApellido());
            stmt.setDate(4, Date.valueOf(est.getFecNac()));
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    @Override
    public List<Estudiante> findAll() {
        List<Estudiante> lista = new ArrayList<>();
        String query = "SELECT * FROM estudiante";
        try(Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)){
            while(rs.next()){
                Estudiante aux = new Estudiante(rs.getInt("legajo"), rs.getInt("dni"), rs.getString("nombre"), rs.getString("apellido"), rs.getDate("fecNac").toLocalDate());
                lista.add(aux);
            }
        }catch(Exception ex){
            System.out.println("ERROR: " + ex.getMessage());
        }
        return lista;
    }

    @Override
    public Estudiante findById(Integer id) {
        // Inicializo un objeto Estudiante en null. Si la base de datos no encuentra ese legajo, devolveré este null.
        Estudiante estudianteEncontrado = null;
        
        // Armo mi consulta SQL, filtrando específicamente por el legajo.
        String sql = "SELECT * FROM estudiante WHERE legajo = ?";
        
        // Preparo la consulta dentro del try-with-resources para asegurarme de que se cierren los recursos solos.
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Reemplazo el símbolo "?" de mi consulta SQL por el valor del id (legajo) que recibo por parámetro.
            stmt.setInt(1, id);
            
            // Ejecuto la consulta y guardo la tabla de resultados en el ResultSet.
            try (ResultSet rs = stmt.executeQuery()) {
                
                // Verifico si SQL me devolvió al menos una fila.
                if (rs.next()) {
                    
                    // Si entró acá, es porque encontró al estudiante. Armo mi objeto usando los datos de la base.
                    estudianteEncontrado = new Estudiante(
                            rs.getInt("legajo"), 
                            rs.getInt("dni"), 
                            rs.getString("nombre"), 
                            rs.getString("apellido"), 
                            rs.getDate("fecNac").toLocalDate()
                    );
                }
            }
            
        } catch (Exception e) {
            // Si algo se rompe durante la consulta, lo imprimo para saber qué falló.
            System.out.println("ERROR: " + e.getMessage());
        }
        
        // Retorno el estudiante con sus datos cargados (null si el legajo no existía).
        return estudianteEncontrado;
    }

    @Override
    public void update(Estudiante est) {
        // Armo mi consulta SQL para actualizar los datos. 
        // "WHERE legajo = ?" para modificar solo a ese estudiante específico.
        String sql = "UPDATE estudiante SET dni = ?, nombre = ?, apellido = ?, fecNac = ? WHERE legajo = ?";
        
        // Preparo la consulta dentro de mi try-with-resources.
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Asigno los valores en el mismo orden en que puse los signos de interrogación en el SET.
            stmt.setInt(1, est.getDni());
            stmt.setString(2, est.getNombre());
            stmt.setString(3, est.getApellido());
            stmt.setDate(4, Date.valueOf(est.getFecNac())); // Convierto mi LocalDate de Java a Date de SQL
            
            // Asigno el legajo al último signo de interrogación, que corresponde al WHERE.
            stmt.setInt(5, est.getLegajo());
            
            // Ejecuto la actualización en la base de datos. (Uso executeUpdate para INSERT, UPDATE o DELETE)
            stmt.executeUpdate();
            
        } catch (Exception e) {
            // Si algo falla, imprimo el error por consola para saber qué pasó.
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        // Armo mi consulta SQL para eliminar un registro. 
        // Incluir el WHERE para no borrar toda la tabla!
        String sql = "DELETE FROM estudiante WHERE legajo = ?";
        
        // Preparo la consulta dentro de mi try-with-resources.
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            // Reemplazo el signo de interrogación por el id (legajo) que recibo por parámetro.
            stmt.setInt(1, id);
            
            // Ejecuto la eliminación en la base de datos.
            stmt.executeUpdate();
            
        } catch (Exception e) {
            // Si algo falla, muestro un mensaje con el error.
            System.out.println("ERROR al intentar eliminar el registro: " + e.getMessage());
        }
    }
    
    // Metodo Auxiliar para evitar DNIs repetidos
    public Estudiante buscarPorDni(int dni) {
        Estudiante estudiante = null;
        String sql = "SELECT legajo, dni, nombre, apellido, fecNac FROM estudiante WHERE dni = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, dni);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    estudiante = new Estudiante(
                        rs.getInt("legajo"),
                        rs.getInt("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getDate("fecNac").toLocalDate()
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar estudiante por DNI: " + e.getMessage());
        }
        return estudiante;
    }
}