package com.catedraverde.dao;
import com.catedraverde.modelo.Usuario; import com.catedraverde.controlador.ConexionBD;
import java.sql.*; import java.util.*;
public class UsuarioDAO {
    public static Usuario autenticar(String correo,String pass){
        String sql="SELECT id,nombre,correo,contrasena,rol FROM usuarios WHERE correo=? AND contrasena=?";
        try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,correo); ps.setString(2,pass); try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return new Usuario(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5)); } }catch(SQLException e){ e.printStackTrace(); } return null;
    }
    public static List<Usuario> listar(){ List<Usuario> l=new ArrayList<>(); String sql="SELECT id,nombre,correo,contrasena,rol FROM usuarios"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()){ while(rs.next()) l.add(new Usuario(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5))); }catch(SQLException e){ e.printStackTrace(); } return l; }
    public static String crear(Usuario u){ String sql="INSERT INTO usuarios (nombre,correo,contrasena,rol) VALUES (?,?,?,?)"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,u.getNombre()); ps.setString(2,u.getCorreo()); ps.setString(3,u.getContrasena()); ps.setString(4,u.getRol()); ps.executeUpdate(); return "OK";}catch(SQLException e){ e.printStackTrace(); return e.getMessage(); } }
    public static boolean eliminar(int id){ String sql="DELETE FROM usuarios WHERE id=?"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); return ps.executeUpdate()>0;}catch(SQLException e){ e.printStackTrace(); } return false; }
}
