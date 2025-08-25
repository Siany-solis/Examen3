package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CONEXIONBD {
    // Datos de conexión
    private static final String URL = "jdbc:sqlserver://PALMTI02PR7412:1433;databaseName=MusicaFactory;encrypt=false;trustServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASSWORD = "Utn123**";

    // Método para conectar
    public static Connection conectar() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión exitosa!");
            return con;
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    // Prueba de conexión
    public static void main(String[] args) {
        Connection conexion = conectar();
        if(conexion != null){
            try {
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
