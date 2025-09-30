package com.catedraverde.controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.util.Properties;

public class ConexionBD {
    
    private static Properties props = new Properties();
    
    // Bloque estático para cargar las propiedades al iniciar la clase
    static {
        try {
            // Cargar el archivo database.properties desde resources
            InputStream input = ConexionBD.class.getClassLoader()
                    .getResourceAsStream("database.properties");
            
            if (input == null) {
                System.out.println("ERROR: No se encontró database.properties");
            } else {
                props.load(input);
                System.out.println("✓ Configuración de BD cargada correctamente");
                input.close();
            }
        } catch (Exception e) {
            System.out.println("ERROR al cargar database.properties:");
            e.printStackTrace();
        }
    }
    
    public static Connection getConnection() throws SQLException {
        // Leer datos del archivo properties
        String host = props.getProperty("db.host");
        String port = props.getProperty("db.port");
        String dbName = props.getProperty("db.name");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");
        
        // Construir la URL de conexión
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName 
                   + "?useSSL=false&serverTimezone=UTC";
        
        // Establecer y retornar la conexión
        return DriverManager.getConnection(url, user, password);
    }
}