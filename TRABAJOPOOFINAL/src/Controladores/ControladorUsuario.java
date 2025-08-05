package Controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.registrousuario;
import Modelo.Usuario;
import Formatos.*;
import DAO.*;
import Vista.PrincipalAdmin;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableCellRenderer;
public class ControladorUsuario  implements ActionListener {
    registrousuario vista;
    CRUDUsuario crud;
    Usuario Usu;
    
    public ControladorUsuario (registrousuario f1){
        vista= f1;
        vista.jbtnRegistrar.addActionListener(this);
        vista.jbtnConsultar.addActionListener(this);
        vista.jbtnActualizar.addActionListener(this);
        vista.jbtnEliminar.addActionListener(this);
        vista.jbtnSALIR1.addActionListener(this);
        crud = new CRUDUsuario();
        crud.MostrarUsuarioEnTabla(vista.jtblregisusuario,vista.jlblCantidad);
        CentrarTabla();
        FormatoUsuario.Presentacion(f1);
        FormatoUsuario.Estado1(f1);
        vista.setVisible(true);
    }
    void LeerUsuario(){
        Usu = new Usuario();
        Usu.setNombre(vista.jtxtnombre.getText());
        Usu.setApellido(vista.jtxtapellido.getText());
        Usu.setCorreo(vista.jtxtcorreo.getText());
        Usu.setContraseña(vista.jpfContraseña.getText());
    }
    
    void ActualizarTabla(){
        crud = new CRUDUsuario();
        crud.MostrarUsuarioEnTabla(vista.jtblregisusuario, vista.jlblCantidad);
        FormatoUsuario.Estado1(vista);
        FormatoUsuario.LimpiarEntradas(vista);
    }
    
    private void CentrarTabla(){
        DefaultTableCellRenderer ct = new DefaultTableCellRenderer();
        ct.setHorizontalAlignment(JLabel.CENTER);
        for(int i=0;i<vista.jtblregisusuario.getColumnCount();i++){
        vista.jtblregisusuario.getColumnModel().getColumn(i).setCellRenderer(ct);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.jbtnRegistrar){
           LeerUsuario();
           crud = new CRUDUsuario();
           crud.InsertarRegistroUsu(Usu);
           ActualizarTabla();
       }
       
       if (e.getSource() == vista.jbtnConsultar){
           int idusu = Mensajes.M2("Ingrese el ID de la catagoria a buscar");
           crud = new CRUDUsuario();
           Usu = crud.ObtenerRegistroUsu(idusu);
           if(Usu==null){
               Mensajes.M1("El ID" +idusu+ "no existe en la tabla categoria");
           }else{
               vista.jtxtIdUsuario.setText(Integer.toString(Usu.getIdusuario()));
               vista.jtxtnombre.setText(Usu.getNombre());
               vista.jtxtapellido.setText(Usu.getApellido());
               vista.jtxtcorreo.setText(Usu.getCorreo());
               vista.jpfContraseña.setText(Usu.getContraseña());    
               FormatoUsuario.Estado2(vista);
           }
       }
       if(e.getSource()== vista.jbtnActualizar){
           LeerUsuario();
           Usu.setIdusuario(Integer.parseInt(vista.jtxtIdUsuario.getText()));
           crud = new CRUDUsuario();
           crud.ActualizarRegistroUsu(Usu);
           ActualizarTabla();
       }
       if(e.getSource()==vista.jbtnEliminar){
           int respuesta = Mensajes.M3("Confirmar...!!!","¿Desea eliminar el registro?");
           if(respuesta==0){
               int idusu = Integer.parseInt(vista.jtxtIdUsuario.getText());
               crud = new CRUDUsuario();
               crud.EliminarRegistroUsu(idusu);
               ActualizarTabla();
           }
       }
       if(e.getSource()==vista.jbtnSALIR1){
           vista.dispose();
           PrincipalAdmin pad = new PrincipalAdmin();
           ControladorPrincAdmin ct = new ControladorPrincAdmin(pad);
           pad.setVisible(true);  
       }
    }
       
}
