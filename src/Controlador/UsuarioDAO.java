/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import modelo.*;
import java.sql.*;

public class UsuarioDAO {
    public static Usuario buscarPorID(String id) throws SQLException, ClassNotFoundException {
        Connection con = ConexionBD.conectar();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM usuarios WHERE id = ?");
        ps.setString(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String tipo = rs.getString("rol_id");
            Usuario u;
            switch (tipo) {
                case "1" -> u = new Trabajador(id);
                case "2" -> u = new Tecnico(id);
                case "3" -> u = Administrador.getInstancia(id);
                default -> {
                    return null;
                }
            }
            u.setPassword(rs.getString("contraseña"));
            u.setDebeCambiarClave(rs.getBoolean("debe_cambiar_contraseña"));
            return u;
        }
        return null;
    }
    
    public boolean insertarUsuario(Usuario usuario) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO usuarios (id_usuario, password, nombre, email, id_rol, bloqueado, debe_cambiar_password) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, usuario.getId());
            pstmt.setString(2, usuario.getPassword());
            pstmt.setString(3, usuario.getNombre());
            pstmt.setString(4, usuario.getEmail());
            pstmt.setInt(5, usuario.getId_rol());
            pstmt.setBoolean(6, usuario.isBloqueado());
            pstmt.setBoolean(7, usuario.debeCambiarClave());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
     public boolean autenticarUsuario(String idUsuario, String password) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ? AND password = ? AND bloqueado = false";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, idUsuario);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean cambiarPassword(String idUsuario, String nuevaPassword) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE usuarios SET password = ?, debe_cambiar_password = false WHERE id_usuario = ?";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nuevaPassword);
            pstmt.setString(2, idUsuario);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean incrementarFallas(String idUsuario) {
        String sql = "UPDATE usuarios SET fallas = fallas + 1 WHERE id_usuario = ?";
        // Lógica para bloquear si alcanza 3 fallas
        return ejecutarActualizacion(sql, idUsuario);
    }

    // Más métodos según necesidades...

    private boolean ejecutarActualizacion(String sql, String idUsuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}


