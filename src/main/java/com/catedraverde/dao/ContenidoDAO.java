package com.catedraverde.dao;
import com.catedraverde.modelo.Contenido; import com.catedraverde.controlador.ConexionBD;
import java.sql.*; import java.util.*;
public class ContenidoDAO {
    public static List<Contenido> listar(){ List<Contenido> l=new ArrayList<>(); String sql="SELECT id,titulo,descripcion,url_archivo,fecha_publicacion,admin_id FROM contenido"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()){ while(rs.next()) l.add(new Contenido(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getTimestamp(5),rs.getInt(6))); }catch(SQLException e){ e.printStackTrace(); } return l; }
    public static String crear(Contenido ct){ String sql="INSERT INTO contenido (titulo,descripcion,url_archivo,fecha_publicacion,admin_id) VALUES (?,?,?,NOW(),?)"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,ct.getTitulo()); ps.setString(2,ct.getDescripcion()); ps.setString(3,ct.getUrlArchivo()); ps.setInt(4,ct.getAdminId()); ps.executeUpdate(); return "OK"; }catch(SQLException e){ e.printStackTrace(); return e.getMessage(); } }
    public static boolean eliminar(int id){ String sql="DELETE FROM contenido WHERE id=?"; try(Connection c=ConexionBD.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); return ps.executeUpdate()>0; }catch(SQLException e){ e.printStackTrace(); } return false; }
}
