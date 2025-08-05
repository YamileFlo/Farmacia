package DAO;

import Formatos.Mensajes;
import Modelo.ReporteVentas;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class CRUDReporteVentas extends ConectarBD{
    
    public void MostrarReportes(JTable tabla){
        String[] TituloTabla = {"Codigo","IdUsuario","N°Serie","Cliente",
                            "FechaVenta","Monto Total"};
            DefaultTableModel modelotabla = new DefaultTableModel(null,TituloTabla);
            tabla.setModel(modelotabla);
            try{
                rs = st.executeQuery("SELECT * FROM venta;");
                while(rs.next()){
                    ReporteVentas rprod = new ReporteVentas();
                    rprod.setIdventa(rs.getInt(1));
                    rprod.setIdusuario(rs.getInt(2));
                    rprod.setSerienume_comprobante(rs.getString(3));
                    rprod.setNombre(rs.getString(4));
                    rprod.setApellidos(rs.getString(5));
                    rprod.setFechaVenta(rs.getString(6));
                    rprod.setPreciototal(rs.getFloat(7));
                    modelotabla.addRow(rprod.ReportedeVentas());
                }
            }catch(Exception ex){
                Mensajes.M1("Error no se puede mostrar los reportes de ventas..."+ex);
            }
    }
    
    
    public void Mostrar_Fecha(JTable tabla, String FechaVenta){
        String[] TituloTabla = {"Codigo","IdUsuario","N°Serie","Cliente",
                            "FechaVenta","Monto Total"};
            DefaultTableModel modelotabla = new DefaultTableModel(null,TituloTabla);
            tabla.setModel(modelotabla);
            ReporteVentas rprt = null;
        try{
            ps = conexion.prepareStatement("SELECT * FROM venta WHERE FechaVenta = ?");
            ps.setString(1, FechaVenta);
            rs = ps.executeQuery();
            while(rs.next()){
                rprt = new ReporteVentas();
                rprt.setIdventa(rs.getInt(1));
                rprt.setIdusuario(rs.getInt(2));
                rprt.setSerienume_comprobante(rs.getString(3));
                rprt.setNombre(rs.getString(4));
                rprt.setApellidos(rs.getString(5));
                rprt.setFechaVenta(rs.getString(6));
                rprt.setPreciototal(rs.getFloat(7));
                modelotabla.addRow(rprt.ReportedeVentas());
            }
        }catch(Exception ex){
            Mensajes.M1("ERROR NO SE PUEDE RECUPERAR EL REPORTE.."+ex);
        }     
    }
    
}
