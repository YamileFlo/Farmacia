package Controladores;

import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorAseo implements ActionListener {

    private final Aseo formulario;

    public ControladorAseo(Aseo formulario) {
        this.formulario = formulario;
        this.formulario.jBCepillos.addActionListener(this);
        this.formulario.jBDesodorantes.addActionListener(this);
        this.formulario.jBHisopos.addActionListener(this);
        this.formulario.jBJabones.addActionListener(this);
        this.formulario.jbttnSeguirComprando.addActionListener(this);
        this.formulario.jBToallas.addActionListener(this);
        this.formulario.jbttnVerCarrito.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == formulario.jbttnSeguirComprando) {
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
        if (e.getSource() == formulario.jBJabones) {
            jabones ja = new jabones();
            ControladorJabones c = new ControladorJabones(ja);
            ja.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jBCepillos) {
            cepillos cep = new cepillos();
            ControladorCepillos c = new ControladorCepillos(cep);
            cep.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jBHisopos) {
            System.out.println("jeniffer la mejor");
            hisopos hiso = new hisopos();
            ControladorHisopos c = new ControladorHisopos(hiso);
            hiso.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jBDesodorantes) {
            desodorantes des = new desodorantes();
            ControladorDesodorantes c = new ControladorDesodorantes(des);
            des.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jBToallas) {
            toallas toa = new toallas();
            ControladorToallas c = new ControladorToallas(toa);
            toa.setVisible(true);
            formulario.dispose();

        }
    }
}
