package mvc_sql.Conection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.io.FileInputStream;
import java.util.Properties;

public class DBConection {

    public static Connection getConnection() {
        
        // Uso try-with-resources para leer el archivo de configuración directamente
        try (FileInputStream in = new FileInputStream("config.properties")) {
            
            // Instancio el objeto Properties y cargo el archivo
            Properties props = new Properties();
            props.load(in);
            
            // Retorno la conexión de forma directa en una sola línea, leyendo las claves del archivo
            return DriverManager.getConnection(
                    props.getProperty("db.url"), 
                    props.getProperty("db.user"), 
                    props.getProperty("db.password")
            );
            
        } catch (Exception e) {
            // Si algo falla, muestro el error y retorno null 
            System.out.println("ERROR al establecer la conexión con la base de datos: " + e.getMessage());
            return null;
        }
    }
}
