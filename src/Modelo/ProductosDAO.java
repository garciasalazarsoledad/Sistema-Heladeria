package Modelo;

import Util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductosDAO {
    ConexionBD conectar = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    //METODO PARA EL BOTON LISTAR
    public List<Productos> listar() {
        List<Productos>datos = new ArrayList<>();
        String sql = "select * from productos";
        try{
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while (rs.next()){
                Productos u = new Productos ();
                u.setId(rs.getInt(1));
                u.setNombre(rs.getString(2));
                u.setPrecio(rs.getInt(3));           
            }
        } catch (Exception e){
            e.printStackTrace(); 
        }finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return datos;
    }
    
    //METODO PARA EL BOTON AGREGAR
    public int agregarDAO (Productos u){
        String sql = "insert into Productos (nombre, precio) values (?,?,?,?) ";
        try{
            
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, u.getNombre());
            ps.setInt(2, u.getPrecio());
        
            ps.executeUpdate();
        }catch (Exception e){
            e.printStackTrace(); 
        }finally {
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return 1;
    }
    //METODO PARA EL BOTON ACTUALIZAR
    public int Actualizar (Productos u){
        String sql = "update productos set nombre=?, precio=? Where id=?";
        try {
            con= conectar.conectar ();
            ps=con.prepareStatement (sql);
            ps.setString (1, u.getNombre());
            ps.setInt (2, u.getPrecio());
            ps.setInt (3, u.getId());
            
            ps.executeUpdate();
        } catch (Exception e) {
        }
        return 1;
    }
   
    
    //METODO PARA ELIMINAR
    public void eliminar (int id){
        String sql="delete from usuarios where id="+id;
        try{
            con= conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.executeUpdate();
        } catch(Exception e){
            
        }
    }
}
