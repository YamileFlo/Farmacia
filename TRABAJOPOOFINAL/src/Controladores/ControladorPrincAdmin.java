package Controladores;
//Librerias
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.*;


public class ControladorPrincAdmin implements ActionListener{
    PrincipalAdmin vista;
    public ControladorPrincAdmin(PrincipalAdmin p1){
        this.vista = p1;
        vista.jmitemCerrarSesion.addActionListener(this);
        vista.jmitemSalir.addActionListener(this);
        vista.jmitemClientes.addActionListener(this);
        vista.jmitemProductos.addActionListener(this);
        vista.jmitemReporteVentas.addActionListener(this);
        vista.setLocationRelativeTo(null);
        p1.setDefaultCloseOperation(p1.EXIT_ON_CLOSE);
        p1.setTitle("APLICACION DE ADMINISTRADOR");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.jmitemCerrarSesion){
            vista.dispose();
            Iniciosesion re= new Iniciosesion();
            ControladorIniciosesion cnt = new ControladorIniciosesion(re);
            re.setVisible(true);
        }
        if(e.getSource() == vista.jmitemSalir){
            System.exit(0);
        }
        if(e.getSource() == vista.jmitemProductos){
            vista.dispose();
            RegistroProductos rp = new RegistroProductos();
            ControladorRegistroProductos control = new ControladorRegistroProductos(rp);
            rp.setVisible(true);
            
        }
        if(e.getSource() == vista.jmitemClientes){
            vista.dispose();
            registrousuario ru = new registrousuario();
            ControladorUsuario cont = new ControladorUsuario(ru);
            ru.setVisible(true);
        }
        if(e.getSource() == vista.jmitemReporteVentas){
            vista.dispose();
            Report_Venta rvnt = new Report_Venta();
            ControladorReporteVentas report = new ControladorReporteVentas(rvnt);
            rvnt.setVisible(true);
            rvnt.setLocationRelativeTo(null);
        }
    }         
}
