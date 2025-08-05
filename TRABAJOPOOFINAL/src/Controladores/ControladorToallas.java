package Controladores;

import DAO.CRUDProductos;
import Modelo.ModeloProductos;
import Modelo.ProductoCategoria;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import net.miginfocom.swing.MigLayout;

public class ControladorToallas implements ActionListener, ProductoCategoria {

    private final toallas  formulario;

    public ControladorToallas(toallas formulario) {
        this.formulario = formulario;
        this.formulario.jbttnRegresar.addActionListener(this);
        this.formulario.jbttnSeguirComprando1.addActionListener(this);
        this.formulario.jbttnVerCarrito.addActionListener(this);
        jarabe.clear();
        llenarProductos();

    }

    public void llenarProductos() {
     
        CRUDProductos prod = new CRUDProductos();
        prod.ObtenerProductosPorCategoria();
        formulario.PanelProductos.setLayout(new MigLayout("wrap 4, insets 35, gap 40px 40px, align center, fill","fill,align center"));
        formulario.PanelProductos.removeAll();
        for (ModeloProductos aseo : jarabe) {
            System.out.println(aseo.getNombre());
            if (aseo.getTipo().equals("TOALLAS")) {
                 
                PlantillaProducto p = new PlantillaProducto();
                p.Titulo.setText(aseo.getNombre());
                p.lblPrecio.setText("S/" + aseo.getPrecio());
                p.lblImagen.setIcon(new ImageIcon(getClass().getResource("/Imagenes/" + aseo.getNombre().toLowerCase() + ".png")));
                p.jbtnAñadir.setName(aseo.getIdproducto());
                formulario.PanelProductos.add(p);

                formulario.PanelProductos.revalidate();
                formulario.PanelProductos.repaint();
                ControladorPlantillaProducto ctrl = new ControladorPlantillaProducto(p);
            }

        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == formulario.jbttnRegresar) {
            Aseo past = new Aseo();
            ControladorAseo ca =new ControladorAseo(past);
            past.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jbttnSeguirComprando1) {
            Principal pr = new Principal();
            ControladorPrincipal cp = new ControladorPrincipal(pr);
            pr.setVisible(true);
            formulario.dispose();
        }
        if (e.getSource() == formulario.jbttnVerCarrito) {
            Carrito pr = new Carrito();
            ControladorCarrito c = new ControladorCarrito(pr);
            pr.setVisible(true);
            formulario.dispose();
        }
    }

}
