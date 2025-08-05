package Controladores;

import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorPastillas implements ActionListener {

    private final Pastillas formulario;

    public ControladorPastillas(Pastillas formulario) {
        this.formulario = formulario;
        this.formulario.JBAntialergicos.addActionListener(this);
        this.formulario.jBAnalgesicos.addActionListener(this);
        this.formulario.jBAntidiarreicos.addActionListener(this);
        this.formulario.jbttnSeguirComprando.addActionListener(this);
        this.formulario.jbttnVerCarrito.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == formulario.jbttnSeguirComprando) {
            System.out.println("ehs");
            Principal pr = new Principal();
            ControladorPrincipal contprin = new ControladorPrincipal(pr);
            pr.setVisible(true);
            formulario.dispose();

        }
        if (e.getSource() == formulario.jbttnVerCarrito) {
            Carrito pr = new Carrito();
            ControladorCarrito c = new ControladorCarrito(pr);
            pr.setVisible(true);
            formulario.dispose();

        }
        if (e.getSource() == formulario.JBAntialergicos) {
            Antialérgicos antale = new Antialérgicos();
            ControladorAntialergicos c = new ControladorAntialergicos(antale);
            antale.setVisible(true);
            formulario.dispose();

        }
        if (e.getSource() == formulario.jBAnalgesicos) {
            Analgésicos analg = new Analgésicos();
            ControladorAnalgesicos c = new ControladorAnalgesicos(analg);
            analg.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jBAntidiarreicos) {
            Antidiarreicos antdi = new Antidiarreicos();
            ControladorAntidiarreicos c = new ControladorAntidiarreicos(antdi);
            antdi.setVisible(true);
            formulario.dispose();

        }
    }

}
