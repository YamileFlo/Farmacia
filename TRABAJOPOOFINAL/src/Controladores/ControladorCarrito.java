package Controladores;

import Modelo.CarritodeCompras;
import Modelo.ModeloCarrito;
import Vista.Carrito;
import Vista.Principal;
import Vista.metodopago;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

public class ControladorCarrito implements ActionListener, CarritodeCompras {

    private final Carrito comp;

    public ControladorCarrito(Carrito comp) {
        this.comp = comp;
        llenarTabla();
        calcularMontoF();
        this.comp.JSeguirComprando.addActionListener(this);
        this.comp.JPagar.addActionListener(this);
    }

    private void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) comp.jcontenido.getModel();
        for (ModeloCarrito carrito1 : carrito) {
            modelo.addRow(new Object[]{carrito1.getCant(), carrito1.getNom(), "S/." + carrito1.getPrecio()});
        }
    }

    private void calcularMontoF() {
        double suma = 0;
        for (ModeloCarrito carrito1 : carrito) {
            suma = suma + carrito1.getPrecio();
        }
        comp.lblTotal.setText("S/." + suma);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == comp.JSeguirComprando) {
            Principal pr = new Principal();
            ControladorPrincipal cp = new ControladorPrincipal(pr);
            pr.setVisible(true);
            comp.dispose();
        }
        if (e.getSource() == comp.JPagar) {
            metodopago pr = new metodopago();
            ControladorMetododePago controladord= new ControladorMetododePago(pr);
            pr.setVisible(true);
            comp.dispose();
        }
    }

}
