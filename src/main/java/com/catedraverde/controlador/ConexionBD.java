package com.catedraverde.controlador;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConexionBD {
    // Ajusta las credenciales en tu entorno
    private static final String URL = "jdbc:mysql://localhost:3306/proyectointegrador?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "1004528349!Mysql";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
