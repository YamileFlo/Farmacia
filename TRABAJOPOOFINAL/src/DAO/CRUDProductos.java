package DAO;
//Librerias

import Formatos.Mensajes;
import Modelo.ModeloProductos;
import Modelo.ProductoCategoria;
import Modelo.RegistrodeProductos;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableModel;

public class CRUDProductos extends ConectarBD implements ProductoCategoria {

    public CRUDProductos() {
    }
    //mostrar en la tabla la lista de los registros

    public void MostrarProductosEnTabla(JTable tabla, JLabel etiqueta) {
        String[] TituloTabla = {"Nro", "Codigo", "Nombre", "Categoria", "Presentacion",
            "Stock", "Precio Un.", "Fecha Venc."};
        DefaultTableModel modelotabla = new DefaultTableModel(null, TituloTabla);
        tabla.setModel(modelotabla);
        try {
            rs = st.executeQuery("SELECT idproducto,nombre,categoria,presentacion,stock,precio,fecha_venc, indicadorp FROM productos WHERE indicadorp='S'");
            int contreg = 0;
            while (rs.next()) {
                contreg++;
                RegistrodeProductos rprod = new RegistrodeProductos();
                rprod.setIdproducto(rs.getInt(1));
                rprod.setNombre(rs.getString(2));
                rprod.setCategoria(rs.getString(3));
                rprod.setPresentacion(rs.getString(4));
                rprod.setStock(rs.getInt(5));
                rprod.setPrecio(rs.getDouble(6));
                rprod.setFecha_venc(rs.getString(7));
                rprod.setIndicador(rs.getString(8));
                modelotabla.addRow(rprod.RegistrarDatos(contreg));
            }
            etiqueta.setText("Cantidad de Registros: " + contreg);
            conexion.close();
        } catch (Exception ex) {
            Mensajes.M1("Error no se puede mostrar los registros de productos..." + ex);
        }
    }

    //metodo para registrar producto
    public void InsertarProducto(RegistrodeProductos rprod) {
        try {
            ps = conexion.prepareStatement("INSERT INTO productos(nombre,categoria,presentacion,stock,precio,fecha_venc,indicadorp) VALUES (?,?,?,?,?,?,'S');");
            ps.setString(1, rprod.getNombre());
            ps.setString(2, rprod.getCategoria());
            ps.setString(3, rprod.getPresentacion());
            ps.setInt(4, rprod.getStock());
            ps.setDouble(5, rprod.getPrecio());
            ps.setString(6, rprod.getFecha_venc());
            ps.executeUpdate();
            Mensajes.M1("Registro insertado");
            conexion.close();
        } catch (Exception ex) {
            Mensajes.M1("ERROR NO SE PUEDE INSERTAR EL PRODUCTO" + ex);
        }
    }

    public RegistrodeProductos ObtenerRegistroProducts(int idprod) {
        RegistrodeProductos rprod = null;
        try {
            rs = st.executeQuery("SELECT idproducto,nombre,categoria,presentacion,stock,precio,fecha_venc,indicadorp FROM productos WHERE indicadorp='S' AND idproducto=" + idprod);
            if (rs.next()) {
                rprod = new RegistrodeProductos();
                rprod.setIdproducto(rs.getInt(1));
                rprod.setNombre(rs.getString(2));
                rprod.setCategoria(rs.getString(3));
                rprod.setPresentacion(rs.getString(4));
                rprod.setStock(rs.getInt(5));
                rprod.setPrecio(rs.getDouble(6));
                rprod.setFecha_venc(rs.getString(7));
                rprod.setIndicador(rs.getString(8));
            }
        } catch (Exception ex) {
            Mensajes.M1("ERROR NO SE PUEDE RECUPERAR EL REGISTRO..." + ex);
        }
        return rprod;
    }

    public void ModificarRegistroProducts(RegistrodeProductos rprod) {
        try {
            ps = conexion.prepareStatement("UPDATE productos SET nombre = ?, categoria = ?,presentacion = ?,stock = ?,precio = ?,fecha_venc = ? WHERE idproducto = ?;");
            ps.setString(1, rprod.getNombre());
            ps.setString(2, rprod.getCategoria());
            ps.setString(3, rprod.getPresentacion());
            ps.setInt(4, rprod.getStock());
            ps.setDouble(5, rprod.getPrecio());
            ps.setString(6, rprod.getFecha_venc());
            ps.setInt(7, rprod.getIdproducto());
            ps.executeUpdate();
            Mensajes.M1("Registro actualizado...");
            conexion.close();
        } catch (Exception ex) {
            Mensajes.M1("ERROR NO SE PUEDE ACTUALIZAR EL REGISTRO" + ex);
        }
    }

    public void EliminarRegistro(int idprod) {
        try {
            ps = conexion.prepareStatement("UPDATE productos SET indicadorp='N' WHERE idproducto=?;");
            ps.setInt(1, idprod);
            ps.executeUpdate();
            conexion.close();
        } catch (Exception ex) {
            Mensajes.M1("Error, no ose puede eliminar el registro de categoria..." + ex);
        }
    }

    public void ObtenerProductosPorCategoria() {
        ModeloProductos model;
        try {
            rs = st.executeQuery("SELECT * FROM productos");
            while (rs.next()) {
                model = new ModeloProductos();
                model.setIdproducto(rs.getString(1));
                model.setNombre(rs.getString(2));
                model.setCategoria(rs.getString(3));
                model.setPresentacion(rs.getString(4));
                model.setStock(rs.getInt(5));
                model.setPrecio(rs.getDouble(6));
                model.setFecha_venc(rs.getString(7));
                model.setTipo(rs.getString(9));

                switch (model.getCategoria().toUpperCase()) {
                    case "PASTILLAS":
                        pastillas.add(model);
                        break;
                    case "METODOS":
                        metodos.add(model);
                        break;
                    case "JARABES":
                        jarabes.add(model);
                        break;
                    case "ASEO":
                        jarabe.add(model);
                        break;
                    case "INYECTABLES":
                        inyectables.add(model);
                        break;
                    case "GOTAS":
                        gotas.add(model);
                        break;
                }
                todo.add(model);
            }
        } catch (Exception ex) {
            Mensajes.M1("ERROR NO SE PUDIERON OBTENER LOS PRODUCTOS..." + ex);
        }

    }

}
