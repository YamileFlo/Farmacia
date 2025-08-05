package DAO;
//Librerias
import Modelo.Usuario;
import java.sql.ResultSet;
import java.sql.*;

public class CRUDUsuarios {
    public static ConectarBD conexion= new ConectarBD();
    
    public static PreparedStatement sentencia_preparada;
    public static ResultSet resultado;
    public static String sql;
    public static int resultado_numero=0;
    
    public int guardar(String nombre, String apellidos, String correo, String contraseña){
        int resultado=0;
        Connection conexion= null;
        
        String sentencia_guardar= ("Insert Into usuario (nombre, apellidos, correo, contraseña, indicador) VALUES (?,?,?,?,'S')");
        try {
            conexion= ConectarBD.conectar();
            sentencia_preparada = conexion.prepareStatement(sentencia_guardar);
            sentencia_preparada.setString(1, nombre);
            sentencia_preparada.setString(2, apellidos);
            sentencia_preparada.setString(3, correo);
            sentencia_preparada.setString(4, contraseña);            
            resultado = sentencia_preparada.executeUpdate();
            sentencia_preparada.close();
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return resultado;
    }
    
    public String buscarNombre(String correo){
        String busqueda_nombre = null;
        Connection conexion = null;
        try {
            conexion = ConectarBD.conectar();
            String sentencia_buscar = ("SELECT nombre, apellidos FROM usuario WHERE correo= '"+correo+"'");
            sentencia_preparada= conexion.prepareStatement(sentencia_buscar);
            resultado = sentencia_preparada.executeQuery();
            if (resultado.next()) {
                String nombre= resultado.getString("nombre");
                String apellidos= resultado.getString("apellidos");
                busqueda_nombre = (nombre+" "+apellidos);
            }
            conexion.close();
            
        }catch (Exception e){
            System.out.println(e);
        }
        return busqueda_nombre;
    }
    
    public Usuario buscarUsuarioRegistrado (String correo, String contraseña) {
        String busqueda_usuario= null;
        Connection conexion= null;
        Usuario u = new Usuario();
        try{
            conexion= ConectarBD.conectar();
            String sentencia_buscarusuario= ("SELECT idusuario, nombre, apellidos FROM usuario WHERE correo= '"+correo+"' && contraseña = '"+contraseña+"'");
            sentencia_preparada = conexion.prepareStatement(sentencia_buscarusuario);
            resultado= sentencia_preparada.executeQuery();
            
            if (resultado.next()) {
            u.setIdusuario(resultado.getInt(1));
            u.setNombre(resultado.getString(2));
            u.setApellido(resultado.getString(3));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return u;
    }
}
