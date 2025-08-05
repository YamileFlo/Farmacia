package Controladores;

import Vista.boleta;
import Vista.metodopago;
import java.awt.event.ActionEvent;
import Controladores.*;
import java.awt.event.ActionListener;

public class ControladorMetododePago implements ActionListener {

    private final metodopago formulario;

    public ControladorMetododePago(metodopago formulario) {
        this.formulario = formulario;
        this.formulario.jbttnRegresar.addActionListener(this);
        this.formulario.jbtpagar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == formulario.jbtpagar)
        {
            boleta b = new boleta();
            ControladorBoleta controlador= new ControladorBoleta(b);
            b.setVisible(true);
            formulario.dispose();
            
        }
    }
}
