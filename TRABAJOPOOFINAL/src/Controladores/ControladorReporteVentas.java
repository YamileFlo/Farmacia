package Controladores;
//Librerias
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Modelo.ReporteVentas;
import DAO.*;
import Vista.PrincipalAdmin;
import Vista.Report_Venta;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableCellRenderer;

public class ControladorReporteVentas implements ActionListener{
    
    Report_Venta vista;
    CRUDReporteVentas crud;
    ReporteVentas rprt;
    
    ControladorReporteVentas(Report_Venta rv) {
        vista = rv;
        crud = new CRUDReporteVentas();
        vista.jbtnBuscar.addActionListener(this);
        vista.jbtnSALIR3.addActionListener(this);
        vista.jbtnMostrarTodo.addActionListener(this);
        crud.MostrarReportes(vista.jtblReportes);
        CentrarTabla();
        vista.setVisible(true);
    }
    
    private void CentrarTabla(){
        DefaultTableCellRenderer ct = new DefaultTableCellRenderer();
        ct.setHorizontalAlignment(JLabel.CENTER);
        for(int i=0;i<vista.jtblReportes.getColumnCount();i++){
        vista.jtblReportes.getColumnModel().getColumn(i).setCellRenderer(ct);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() == vista.jbtnBuscar){
            String fecha = vista.jtxtBuscar.getText();
            
            crud.Mostrar_Fecha(vista.jtblReportes, fecha);
        }
        
        if(e.getSource() == vista.jbtnMostrarTodo){
            crud.MostrarReportes(vista.jtblReportes);
        }
        
        if(e.getSource()==vista.jbtnSALIR3){
           vista.dispose();
           PrincipalAdmin pad = new PrincipalAdmin();
           ControladorPrincAdmin ct = new ControladorPrincAdmin(pad);
           pad.setVisible(true);  
       }
        
    }
    
}
