package com.catedraverde.dao;
import com.catedraverde.modelo.Usuario; import com.catedraverde.controlador.ConexionBD;
import java.sql.*; 
import java.util.*;
import javax.swing.JOptionPane;
public class UsuarioDAO {
    public static Usuario autenticar(String correo,String pass){
        String sql="SELECT id,nombre,correo,contrasena,rol FROM usuarios WHERE correo=? AND contrasena=?";
        try(Connection c=ConexionBD.getConnection(); 
                PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,correo); ps.setString(2,pass); 
                try(ResultSet rs=ps.executeQuery()){ 
                    if(rs.next()) 
                        return new Usuario(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5)); 
                } 
        }catch(SQLException e){ e.printStackTrace(); 
        } 
        return null;
    }
    public static List<Usuario> listar(){
        List<Usuario> l=new ArrayList<>(); String sql="SELECT id,nombre,correo,contrasena,rol FROM usuarios"; 
        try(Connection c=ConexionBD.getConnection(); 
                PreparedStatement ps=c.prepareStatement(sql); 
                ResultSet rs=ps.executeQuery()){ 
            while(rs.next()) l.add(new Usuario(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5))); 
        }catch(SQLException e){ e.printStackTrace(); 
        } 
        return l; 
    }
    public static String crear(Usuario u){
        String sql="INSERT INTO usuarios (nombre,correo,contrasena,rol) VALUES (?,?,?,?)"; 
        try(Connection c=ConexionBD.getConnection(); 
                PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,u.getNombre()); 
                ps.setString(2,u.getCorreo()); 
                ps.setString(3,u.getContrasena()); 
                ps.setString(4,u.getRol()); 
                ps.executeUpdate(); 
                return "OK";
        }catch(SQLException e){ e.printStackTrace(); 
        return e.getMessage(); 
        } 
    }
    public static boolean eliminar(int id){
        String sql="DELETE FROM usuarios WHERE id=?"; 
        try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); return ps.executeUpdate()>0;}catch(SQLException e){ e.printStackTrace(); } return false; }
    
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

    public static boolean correoExiste(String correo) {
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
    public static String eliminarUsuario(int usuarioId) {
        Connection conn = null;
        try {
            conn = ConexionBD.getConnection();
            conn.setAutoCommit(false);

            eliminarCalificacionesComoUsuario(conn, usuarioId);
            eliminarCalificacionesComoAdmin(conn, usuarioId);
            eliminarActividadesDelUsuario(conn, usuarioId);
            eliminarContenidoComoAdmin(conn, usuarioId);

            String sqlUsuario = "DELETE FROM usuarios WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlUsuario)) {
                stmt.setInt(1, usuarioId);
                int filasAfectadas = stmt.executeUpdate();

                if (filasAfectadas > 0) {
                    conn.commit();
                    return "OK";
                } else {
                    conn.rollback();
                    return "Usuario no encontrado";
                }
            }

        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { }
            }
            return "Error al eliminar usuario: " + e.getMessage();
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { }
            }
        }
    }

    private static void eliminarActividadesDelUsuario(Connection conn, int usuarioId) throws SQLException {
     String sql = "DELETE FROM actividades WHERE usuario_id = ?";
     try (PreparedStatement stmt = conn.prepareStatement(sql)) {
         stmt.setInt(1, usuarioId);
         stmt.executeUpdate();
        }
    }

    private static void eliminarCalificacionesComoUsuario(Connection conn, int usuarioId) throws SQLException {
        String sql = "DELETE FROM calificaciones WHERE usuario_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            stmt.executeUpdate();
        }
    }

    private static void eliminarCalificacionesComoAdmin(Connection conn, int usuarioId) throws SQLException {
        String sql = "DELETE FROM calificaciones WHERE admin_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            stmt.executeUpdate();
        }
    }

    private static void eliminarContenidoComoAdmin(Connection conn, int usuarioId) throws SQLException {
        String sql = "DELETE FROM contenido WHERE admin_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            stmt.executeUpdate();
        }
    }
    
        // Obtener usuario por ID
    public static Usuario obtenerUsuarioPorId(int id) {
        String sql = "SELECT id, nombre, correo, contrasena, rol FROM usuarios WHERE id = ?";
        try (Connection c = ConexionBD.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("contrasena"),
                    rs.getString("rol")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar usuario (sin cambiar contraseña)
    public static boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, correo = ?, rol = ? WHERE id = ?";
        try (Connection c = ConexionBD.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getRol());
            ps.setInt(4, usuario.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Verificar si correo existe en otro usuario (excluyendo el actual)
    public static boolean correoExisteEnOtroUsuario(String correo, int usuarioId) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE correo = ? AND id != ?";
        try (Connection c = ConexionBD.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setInt(2, usuarioId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
