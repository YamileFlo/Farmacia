package DAO;

import Controladores.UsuarioActivo;
import Formatos.Mensajes;
import Modelo.Venta;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Usuario
 */
public class CRUDventa extends ConectarBD implements UsuarioActivo {
    public boolean generarventa(double montototal){
                SimpleDateFormat sd= new SimpleDateFormat("yyyy/MM/dd"); 

        try{
           //preparamos la consulta agregamos 2 parametros (?) a actualiza con el objeto categoria
           ps = conexion.prepareStatement("INSERT INTO venta(idusuario, serienume_comprobante, nombre, apellidos, FechaVenta, preciototal) VALUES(?,?,?,?,?,?);");
           //actualizamos los parametros
           ps.setInt(1,usuario.getIdusuario());//primer parametro
           ps.setInt(2,generarcomprobante());
           ps.setString(3,usuario.getNombre());
           ps.setString(4,usuario.getApellido());
           ps.setString(5, sd.format(new Date()));
           ps.setDouble(6, montototal);
           ps.executeUpdate();//actualizar el scrip y lo ejecuta
           return true;

        }catch(Exception ex){
            return false;
        }    
    }
    public boolean generardetalleventa(Venta v){
        try{
           //preparamos la consulta agregamos 2 parametros (?) a actualiza con el objeto categoria
           ps = conexion.prepareStatement("INSERT INTO detalle_venta(idventa, idproducto, nombre, precio, cantidad, importe) VALUES(?,?,?,?,?,?);");
           //actualizamos los parametros
           ps.setInt(1,v.getIdventa());//primer parametro
           ps.setInt(2,v.getIdproducto());
           ps.setString(3,v.getNombre());
           ps.setDouble(4,v.getPrecio());
           ps.setInt(5, v.getCantidad());
           ps.setDouble(6, v.getImporte());
           ps.executeUpdate();//actualizar el scrip y lo ejecuta
           return true;

        }catch(Exception ex){
            return false;
        } 
    }
    public int obteneridventa (){
       try{
                rs = st.executeQuery("SELECT idventa from venta order by 1 DESC limit 1");
                if(rs.next()){
                    return rs.getInt(1);
                }
                return 0;
            }catch(Exception ex){
                Mensajes.M1("ERROR"+ex);
                return 0;
            } 
    }
    private int generarcomprobante(){
        try{
                rs = st.executeQuery("SELECT serienume_comprobante from venta order by 1 DESC limit 1");
                if(rs.next()){
                    int comprobante= rs.getInt(1);
                    int nuevo= comprobante + 1;
                    return nuevo;
                }
                return 0;
            }catch(Exception ex){
                Mensajes.M1("ERROR"+ex);
                return 0;
            }
    }
}
