package pe.edu.upeu.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLite {
    // La ruta al archivo que ya confirmamos que existe en tu proyecto
    private static final String URL = "jdbc:sqlite:data/padron_db.db";
    private static Connection connection = null;

    public Connection conectar() {
        try {
            // Si la conexión no existe o se cerró, creamos una nueva
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL);
                System.out.println("Conexión establecida con padron_db.db");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar a SQLite: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}