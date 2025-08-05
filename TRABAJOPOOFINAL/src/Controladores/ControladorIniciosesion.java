package Controladores;
//Librerias
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.*;
import DAO.*;
import Formatos.Mensajes;
import Modelo.Usuario;

public class ControladorIniciosesion implements ActionListener, UsuarioActivo {
    Iniciosesion vista;
    CRUDUsuarios crud;
    
    public ControladorIniciosesion(Iniciosesion v2){
        this.vista = v2;
        vista.jbtnIniciarSesion.addActionListener(this);
        vista.jbtnRegistrarse.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.jbtnRegistrarse){
            vista.dispose();
            Registro re= new Registro();
            ControladorRegistro reg = new ControladorRegistro(re);
            re.setVisible(true);  
        }
        if(e.getSource() == vista.jbtnIniciarSesion){
            CRUDUsuarios metodo= new CRUDUsuarios();
            Usuario busqueda_usuario= metodo.buscarUsuarioRegistrado(vista.txtcorreo.getText(), vista.txtcontraseña.getText());
            if (vista.txtcorreo.getText().equals("root") && vista.txtcontraseña.getText().equals("root")) {
                Mensajes.M1("Bienvenido iniciaste sesión como administrador");
                vista.dispose();
                PrincipalAdmin Pa= new PrincipalAdmin();
                ControladorPrincAdmin cont = new ControladorPrincAdmin(Pa);
                Pa.setVisible(true);
            } else if (busqueda_usuario.getIdusuario()!=0) {
                vista.dispose();
                usuario.setIdusuario(busqueda_usuario.getIdusuario());
                usuario.setNombre(busqueda_usuario.getNombre());
                usuario.setApellido(busqueda_usuario.getApellido());
                Principal ventana= new Principal();
                ControladorPrincipal prin = new ControladorPrincipal(ventana);
                ventana.setVisible(true);              
                } else {
                Mensajes.M1("Usuario no encontrado, por favor registrese");
                }
        }
    }
}
