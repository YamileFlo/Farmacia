package Controladores;
//Librerias
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.Registro;
import Vista.Iniciosesion;
import DAO.*;
import Formatos.Mensajes;


public class ControladorRegistro implements ActionListener{
    Registro vista1;
    CRUDUsuarios crud;
    
    public ControladorRegistro(Registro v1){
        this.vista1 = v1;
        vista1.jbtnRegresar.addActionListener(this);
        vista1.jbtnregistrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista1.jbtnRegresar){
            Iniciosesion re= new Iniciosesion();
            ControladorIniciosesion cnt = new ControladorIniciosesion(re);
            re.setVisible(true);
            vista1.dispose();
        }
        if(e.getSource() == vista1.jbtnregistrar){
            CRUDUsuarios metodos= new CRUDUsuarios();
            int i= metodos.guardar(vista1.txtnombre.getText(), vista1.txtapellido.getText(), vista1.txtcorreo.getText(), vista1.txtcontraseña.getText());
            if (i>0) {
            Mensajes.M1("Registrado Correctamente");
            } else {
            Mensajes.M1("Error al registrarse");
            }
        }
    }
}
