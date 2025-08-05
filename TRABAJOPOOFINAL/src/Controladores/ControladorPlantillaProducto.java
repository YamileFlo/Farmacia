package Controladores;

import Modelo.CarritodeCompras;
import Modelo.ModeloCarrito;
import Modelo.ProductoCategoria;
import Vista.PlantillaProducto;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorPlantillaProducto implements ActionListener, CarritodeCompras, ProductoCategoria {

    private final PlantillaProducto plan;

    public ControladorPlantillaProducto(PlantillaProducto plan) {
        this.plan = plan;
        plan.jbtnAñadir.addActionListener(this);
    }

    private int verificar(String nombre) {
        for (int i = 0; i < carrito.size(); i++) {
            if (carrito.get(i).getNom().equals(nombre)) {
                return i;

            }
        }
        return -1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == plan.jbtnAñadir) {
            int id = Integer.parseInt(plan.jbtnAñadir.getName());
            String nombre = plan.Titulo.getText();
            double precio = todo.get(id - 1).getPrecio();
            int cantidad = Integer.parseInt(plan.lblCantidad.getValue().toString());
            double precioprod = precio * cantidad;
            double redondeo = Math.round(precioprod * 100.0) / 100.0;
            ModeloCarrito modelo = new ModeloCarrito();
            int pos = verificar(nombre);
            if (pos == -1) {
                System.out.println(pos);
                modelo.setNom(nombre);
                modelo.setCant(cantidad);
                modelo.setPrecio(redondeo);
                carrito.add(modelo);
            } else {
                carrito.get(pos).setCant(cantidad);
                carrito.get(pos).setPrecio(redondeo);
            }

        }
    }

}
