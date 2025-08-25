package Models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import Database.CONEXIONBD;
public class insertarReproductor {
    public static void registrarReproductor(String tipo, String ruta, int usuarioId) {
        // 👇 Cambié "Models.insertarReproductor" por "insertarReproductor" (que es tu tabla real en SQL Server)
        String sql = "INSERT INTO insertarReproductor (tipo, ruta_archivo, fecha_creacion, usuario_id) VALUES (?, ?, ?, ?)";
        try (Connection con = CONEXIONBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tipo);
            ps.setString(2, ruta);
            ps.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            ps.setInt(4, usuarioId);
            ps.executeUpdate();
            System.out.println("✅ insertarReproductor registrado en BD.");
        } catch (SQLException e) {
            System.err.println("❌ Error registrando reproductor: " + e.getMessage());
        }
    }
}



