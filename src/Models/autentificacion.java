package Models;

import Database.CONEXIONBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class autentificacion {

    public static int autenticarUsuario(String usuario, String contraseña) {
        try (Connection con = CONEXIONBD.conectar()) {
            String sql = "SELECT id FROM Usuario WHERE nombre_usuario=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contraseña);
            var rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                return -1; // usuario o contraseña incorrectos
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1; // error de conexión o SQL
        }
    }


    public static int registrarUsuario(String usuario, String contraseña) {
        try (Connection con = CONEXIONBD.conectar()) {
            String sql = "INSERT INTO Usuario (nombre_usuario, password) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, usuario);
            ps.setString(2, contraseña);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                var rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1); // id del usuario insertado
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // si falla el registro
    }
}



