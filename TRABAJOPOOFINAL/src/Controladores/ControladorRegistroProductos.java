package Controladores;
//Librerias
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.RegistroProductos;
import Modelo.RegistrodeProductos;
import Formatos.*;
import DAO.*;
import Vista.PrincipalAdmin;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableCellRenderer;

public class ControladorRegistroProductos implements ActionListener{
    RegistroProductos vista;
    CRUDProductos crud;
    RegistrodeProductos rprod;
    
    public ControladorRegistroProductos(RegistroProductos r1){
        vista = r1;
        crud = new CRUDProductos();
        vista.jbtnGUARDAR.addActionListener(this);
        vista.jbtnConsultar.addActionListener(this);
        vista.jbtnMODIFICAR.addActionListener(this);
        vista.jbtnELIMINAR.addActionListener(this);
        vista.jbtnSalir4.addActionListener(this);
        crud = new CRUDProductos();
        crud.MostrarProductosEnTabla(vista.jtblListaProductos,vista.jlblcantidadproducts);
        Formato_RegistroProductos.Presentación(r1);
        Formato_RegistroProductos.Estado1(r1);
        CentrarTabla();
        vista.setVisible(true);
    }
    
    void LeerProducto(){
        rprod = new RegistrodeProductos();
        rprod.setNombre(vista.jtxtNombre.getText());
        rprod.setCategoria(vista.jcbxCategoria.getSelectedItem().toString());
        rprod.setPresentacion(vista.jtxtPresent.getText());
        rprod.setStock(Integer.parseInt(vista.jtxtstock.getText()));
        rprod.setPrecio(Double.parseDouble(vista.jtxtPrecio.getText()));
        rprod.setFecha_venc(vista.jtxtFechaVenc.getText());
    }
    
    void ActualizarTabla(){
        crud = new CRUDProductos();
        crud.MostrarProductosEnTabla(vista.jtblListaProductos,vista.jlblcantidadproducts);
        Formato_RegistroProductos.Estado1(vista);
        Formato_RegistroProductos.LimpiarEntradas(vista);
    }
    
    private void CentrarTabla(){
        DefaultTableCellRenderer ct = new DefaultTableCellRenderer();
        ct.setHorizontalAlignment(JLabel.CENTER);
        for(int i=0;i<vista.jtblListaProductos.getColumnCount();i++){
        vista.jtblListaProductos.getColumnModel().getColumn(i).setCellRenderer(ct);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {    
        if(e.getSource() == vista.jbtnGUARDAR){
            LeerProducto();
            crud = new CRUDProductos();
            crud.InsertarProducto(rprod);
            ActualizarTabla();
        }
        
        if(e.getSource() == vista.jbtnConsultar){
            int idprod = Mensajes.M2("Ingrese el id del producto a buscar");
            crud = new CRUDProductos();
            rprod = crud.ObtenerRegistroProducts(idprod);
            if(rprod==null){
                Mensajes.M1("El ID"+idprod+ "no existe en la tabla producto");
            }else{
                vista.jtxtCodigo.setText(Integer.toString(rprod.getIdproducto()));
                vista.jtxtNombre.setText(rprod.getNombre());
                vista.jcbxCategoria.setSelectedItem(rprod.getCategoria());
                vista.jtxtPresent.setText(rprod.getPresentacion());
                vista.jtxtstock.setText(Integer.toString(rprod.getStock()));
                vista.jtxtPrecio.setText(Double.toString(rprod.getPrecio()));
                vista.jtxtFechaVenc.setText(rprod.getFecha_venc());
                Formato_RegistroProductos.Estado2(vista);
            }
        }
        
        if(e.getSource() == vista.jbtnMODIFICAR) {
            LeerProducto();
            rprod.setIdproducto(Integer.parseInt(vista.jtxtCodigo.getText()));
            crud = new CRUDProductos();
            System.out.println(rprod.getNombre());
            crud.ModificarRegistroProducts(rprod);   
            ActualizarTabla();
        }
        
        if(e.getSource() == vista.jbtnELIMINAR){
            int respuesta = Mensajes.M3("Confirmar...!", "¿Desea eliminar el registro?");
            if(respuesta==0){
                int idprod = Integer.parseInt(vista.jtxtCodigo.getText());
                crud = new CRUDProductos();
                crud.EliminarRegistro(idprod);
                ActualizarTabla();
            }
        }
        
        if(e.getSource()==vista.jbtnSalir4){
           vista.dispose();
           PrincipalAdmin pad = new PrincipalAdmin();
           ControladorPrincAdmin ct = new ControladorPrincAdmin(pad);
           pad.setVisible(true);  
       }
    } 
}
