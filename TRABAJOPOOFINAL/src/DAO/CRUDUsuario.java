package DAO;

import Formatos.Mensajes;
import Modelo.Usuario;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableModel;

public class CRUDUsuario extends ConectarBD{
    public CRUDUsuario(){}
    //mostrar en la tabla la lsita de los registros
    public void MostrarUsuarioEnTabla(JTable tabla,JLabel etiqueta){
        String titulos[]={"Nro","Id Categoria","Nombre Categoria","Descripcion"};
        DefaultTableModel modelo = new DefaultTableModel(null,titulos);
        tabla.setModel(modelo);
        try{
            rs= st.executeQuery("SELECT idusuario,nombre,apellidos,correo,contraseña,indicador FROM usuario WHERE indicador='S'");
            int contreg=0;
            while(rs.next()){
                contreg++;
                Usuario Usu = new Usuario();
                Usu.setIdusuario(rs.getInt(1));
                Usu.setNombre(rs.getString(2));
                Usu.setApellido(rs.getString(3));
                Usu.setCorreo(rs.getString(4));
                Usu.setContraseña(rs.getString(5));
                Usu.setIndicador(rs.getString(6));
                modelo.addRow(Usu.RegistroUsuario(contreg));
            }
            etiqueta.setText("Cantidad de Registro : "+contreg);
            conexion.close();
        }catch(Exception ex){
              Mensajes.M1("Error no se puede mostrar los registros de categoria.."+ex);
        }

}
    //metodo que recibe una categoria y realiza la inserccion en la tabla categoria
    public void InsertarRegistroUsu(Usuario Usu){
        try{
           //preparamos la consulta agregamos 2 parametros (?) a actualiza con el objeto categoria
           ps = conexion.prepareStatement("INSERT INTO usuario(nombre,apellidos,correo,contraseña,indicador) VALUES(?,?,?,?,'S');");
           //actualizamos los parametros
           ps.setString(1,Usu.getNombre());//primer parametro
           ps.setString(2,Usu.getApellido());
           ps.setString(3,Usu.getCorreo());
           ps.setString(4,Usu.getContraseña());
           ps.executeUpdate();//actualizar el scrip y lo ejecuta
           Mensajes.M1("Registro insertado");
           conexion.close();
        }catch(Exception ex){
            Mensajes.M1("ERROR NO SE PUEDE INSERTAR LA CATEGORIA"+ex);
        }
       }
        
        //metodo que recibe  un dcategoria y retorna los registros de esa categoria
        public Usuario ObtenerRegistroUsu(int idusuario){
            Usuario Usu=null;
            try{
                rs = st.executeQuery("SELECT idusuario,nombre,apellidos,correo,contraseña,indicador FROM usuario  WHERE indicador='S' AND idusuario="+idusuario);
                if(rs.next()){
                    Usu = new Usuario();
                    Usu.setIdusuario(rs.getInt(1));
                    Usu.setNombre(rs.getString(2));
                    Usu.setApellido(rs.getString(3));
                    Usu.setCorreo(rs.getString(4));
                    Usu.setContraseña(rs.getString(5));
                    Usu.setIndicador(rs.getString(6));
                }
            }catch(Exception ex){
                Mensajes.M1("ERROR NO SE PUEDE RECUPERAR EL REGISTRO.."+ex);
            }
            return Usu;
        }
    //metodo que reciba una categoria y actualiza el registro
        public void ActualizarRegistroUsu(Usuario Usu){
            try{
                ps =conexion.prepareStatement("UPDATE usuario SET nombre=?,apellidos=?,correo=?,contraseña=? WHERE idusuario=?;");
                ps.setString(1,Usu.getNombre());
                ps.setString(2,Usu.getApellido());
                ps.setString(3,Usu.getCorreo());
                ps.setString(4,Usu.getContraseña());
                ps.setInt(5,Usu.getIdusuario());
                ps.executeUpdate();
                Mensajes.M1("Registro actualizado...");
                conexion.close();
            }catch(Exception ex){
                Mensajes.M1("Error mp se puedde actualizar el reegistro de la categoria.."+ex);
            }
        }          
    //metodo que actualiza el indicador para el proceso de eliminacion
    public void EliminarRegistroUsu(int idusuario){
        try{
            ps = conexion.prepareStatement("UPDATE usuario SET indicador='N' WHERE idusuario=?;");
            ps.setInt(1,idusuario);
            ps.executeUpdate();
            conexion.close();
        }catch(Exception ex){
            Mensajes.M1("Error no se puede eliminiar el registro de categoria..."+ex);
        }
            
    }
}
