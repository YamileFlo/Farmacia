package Controladores;

import Vista.Aseo;
import Vista.Iniciosesion;
import Vista.Pastillas;
import Vista.Principal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.jarabes;

public class ControladorPrincipal implements ActionListener {

    Principal vista1;

    public ControladorPrincipal(Principal v1) {
        this.vista1 = v1;
        this.vista1.jbttnCERRARSESION.addActionListener(this);
        this.vista1.jButtAseo.addActionListener(this);
        this.vista1.jButtInyectable.addActionListener(this);
        this.vista1.jButtIraCarrito.addActionListener(this);
        this.vista1.jButtMetodos.addActionListener(this);
        this.vista1.jbtncremas.addActionListener(this);
        this.vista1.jbtngotas.addActionListener(this);
        this.vista1.jbtnjarabe.addActionListener(this);
        this.vista1.jBPastilla.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista1.jbttnCERRARSESION) {
            vista1.dispose();
            Iniciosesion re = new Iniciosesion();
            ControladorIniciosesion cnt = new ControladorIniciosesion(re);
            re.setVisible(true);

        }
        if (e.getSource() == vista1.jBPastilla) {
            Pastillas past = new Pastillas();
            ControladorPastillas c = new ControladorPastillas(past);
            past.setVisible(true);
            vista1.dispose();
        }
        if (e.getSource() == vista1.jButtAseo) {
            Aseo a = new Aseo();
            ControladorAseo c = new ControladorAseo(a);
            a.setVisible(true);
            vista1.dispose();
        }
        if (e.getSource() == vista1.jbtnjarabe) {
            jarabes ja = new jarabes();
            ControladorJarabes c = new ControladorJarabes(ja);
            ja.setVisible(true);
            vista1.dispose();
        }
    }
}
