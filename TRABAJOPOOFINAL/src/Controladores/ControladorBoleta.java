package Controladores;

import DAO.CRUDventa;
import Formatos.Mensajes;
import Modelo.CarritodeCompras;
import static Modelo.CarritodeCompras.carrito;
import Modelo.ModeloCarrito;
import Modelo.ModeloProductos;
import Modelo.ProductoCategoria;
import Modelo.Venta;
import Vista.boleta;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;

public class ControladorBoleta implements ActionListener, CarritodeCompras, UsuarioActivo, ProductoCategoria {

    private final boleta comp;
    private double montofinal;
    private DefaultTableModel DefaultTableModel;

    public ControladorBoleta(boleta comp) {
        this.comp = comp;
        llenarTabla();
        calcularMontoF();
        generarHora();
        this.comp.lblnombre.setText(usuario.getNombre());
        ingresarventa();
        
    }

    private void generarHora() {
        SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");
        Date d = new Date();
        comp.lblfecha.setText(sd.format(d));
    }

    private void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) comp.jcontenidofinal.getModel();
        for (ModeloCarrito carrito1 : carrito)
        {
            modelo.addRow(new Object[]
            {
                carrito1.getCant(), carrito1.getNom(), "S/." + carrito1.getPrecio()
            });
        }
    }

    private void calcularMontoF() {
        double suma = 0;
        for (ModeloCarrito carrito1 : carrito)
        {
            suma = suma + carrito1.getPrecio();
        }
        this.montofinal = suma;
        comp.jpagofinal.setText("S/." + suma);
    }

    private void ingresarventa() {
        CRUDventa crud = new CRUDventa();
        Venta v = new Venta();
        boolean b1=        crud.generarventa(montofinal);
        boolean b2=false;
        v.setIdventa(crud.obteneridventa());

        for (ModeloCarrito carrito1 : carrito)
        {
            v.setIdproducto(obteneridproducto(carrito1.getNom()));
            v.setNombre(carrito1.getNom());
            v.setPrecio(carrito1.getPrecio());
            v.setCantidad(carrito1.getCant());
            v.setImporte(carrito1.getPrecio()* carrito1.getCant()) ;
            b2=crud.generardetalleventa(v);
        }
        if(b1&&b2){
            Mensajes.M1("SE GENERO CORRECTAMENTE LA VENTA");
        }
        else {
            Mensajes.M1("NO SE PUDO GENERAR LA VENTA");
        }
    }
    private int  obteneridproducto(String nombre){
        for (ModeloProductos todo1 : todo)
        {
        if (todo1.getNombre().equals(nombre)) {
            return Integer.parseInt(todo1.getIdproducto());
        }    
        }
       return 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
