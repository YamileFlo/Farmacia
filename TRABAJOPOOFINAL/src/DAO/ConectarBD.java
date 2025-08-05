package DAO;
//Librerias
import java.sql.*;
import Formatos.Mensajes;
import javax.swing.JOptionPane;

public class ConectarBD implements Parametros{
    Connection conexion;
    Statement st;
    ResultSet rs;
    PreparedStatement ps;
    
    public ConectarBD(){
        try{
            Class.forName(DRIVER);
            conexion = DriverManager.getConnection(RUTA,USUARIO,CLAVE);
            st = conexion.createStatement();
        }catch(Exception ex){
            Mensajes.M1("ERROR NO SE PUEDE CONECTAR A LA BASE DE DATOS..."+ex);
        }
    }
    
    public static Connection conectar(){    
         Connection conexion= null;
        try {
            Class.forName(DRIVER);
             conexion = (Connection) DriverManager.getConnection(RUTA,USUARIO,CLAVE);           
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al conectarse a la Base de datos "+e);           
        }
         return conexion;
    } 
}
