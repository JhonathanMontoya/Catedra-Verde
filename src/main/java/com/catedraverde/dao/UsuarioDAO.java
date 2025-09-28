package com.catedraverde.dao;
import com.catedraverde.modelo.Usuario; import com.catedraverde.controlador.ConexionBD;
import java.sql.*; import java.util.*;
import javax.swing.JOptionPane;
public class UsuarioDAO {
    public static Usuario autenticar(String correo,String pass){
        String sql="SELECT id,nombre,correo,contrasena,rol FROM usuarios WHERE correo=? AND contrasena=?";
        try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,correo); ps.setString(2,pass); try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return new Usuario(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5)); } }catch(SQLException e){ e.printStackTrace(); } return null;
    }
    public static List<Usuario> listar(){ List<Usuario> l=new ArrayList<>(); String sql="SELECT id,nombre,correo,contrasena,rol FROM usuarios"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()){ while(rs.next()) l.add(new Usuario(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5))); }catch(SQLException e){ e.printStackTrace(); } return l; }
    public static String crear(Usuario u){ String sql="INSERT INTO usuarios (nombre,correo,contrasena,rol) VALUES (?,?,?,?)"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,u.getNombre()); ps.setString(2,u.getCorreo()); ps.setString(3,u.getContrasena()); ps.setString(4,u.getRol()); ps.executeUpdate(); return "OK";}catch(SQLException e){ e.printStackTrace(); return e.getMessage(); } }
    public static boolean eliminar(int id){ String sql="DELETE FROM usuarios WHERE id=?"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); return ps.executeUpdate()>0;}catch(SQLException e){ e.printStackTrace(); } return false; }
    
    public static String crearUsuario(Usuario usuario) {
        // Verificar si el correo ya existe
        if (correoExiste(usuario.getCorreo())) {
            return "El correo electrónico ya está registrado";
        }

        String sql = "INSERT INTO usuarios (nombre, correo, contrasena, rol) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getContrasena());
            stmt.setString(4, "USUARIO");

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0 ? "OK" : "Error al guardar usuario";

        } catch (SQLException e) {
            e.printStackTrace();
            return "Error de base de datos: " + e.getMessage();
        }
    }

    private static boolean correoExiste(String correo) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE correo = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, correo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
            "Error al verificar el correo en la base de datos.\nInténtelo nuevamente.", 
            "Error de Base de Datos", 
            JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            }

        return false;
    }
}
