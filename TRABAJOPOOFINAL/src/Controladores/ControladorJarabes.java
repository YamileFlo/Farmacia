package Controladores;

import DAO.CRUDProductos;
import Modelo.ModeloProductos;
import Modelo.ProductoCategoria;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import net.miginfocom.swing.MigLayout;


public class ControladorJarabes implements ActionListener,ProductoCategoria {
   
    private final jarabes formulario;

    public ControladorJarabes(jarabes formulario) {
        this.formulario = formulario;
        this.formulario.jbttnSeguirComprando1.addActionListener(this);
        this.formulario.jbttnVerCarrito.addActionListener(this);
        jarabes.clear();
        llenarProductos();
    }

    public void llenarProductos() {
        System.out.println("hola");
        CRUDProductos prod = new CRUDProductos();
        prod.ObtenerProductosPorCategoria();
        formulario.PanelProductos.setLayout(new MigLayout("wrap 4, insets 35, gap 40px 40px, align center, fill", "fill,align center"));
        formulario.PanelProductos.removeAll();
        for (ModeloProductos jarabe : jarabes) {
            if (jarabe.getTipo().equals("JARABES")) {

                PlantillaProducto p = new PlantillaProducto();
                p.Titulo.setText(jarabe.getNombre());
                p.lblPrecio.setText("S/" + jarabe.getPrecio());
                p.lblImagen.setIcon(new ImageIcon(getClass().getResource("/Imagenes/" + jarabe.getNombre().toLowerCase() + ".png")));
                p.jbtnAñadir.setName(jarabe.getIdproducto());
                formulario.PanelProductos.add(p);

                formulario.PanelProductos.revalidate();
                formulario.PanelProductos.repaint();
                ControladorPlantillaProducto ctrl = new ControladorPlantillaProducto(p);
            }

        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == formulario.jbttnSeguirComprando1) {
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
    }
}
