package ni.edu.uam.reforestauam.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:postgresql://localhost:5432/reforestauam";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin"; // Cambia por tu contraseña de PostgreSQL

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}