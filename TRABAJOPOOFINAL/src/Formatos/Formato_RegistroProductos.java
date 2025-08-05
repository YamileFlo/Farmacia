package Formatos;
//Librerias
import Vista.RegistroProductos;

public class Formato_RegistroProductos {
    public static void Presentación(RegistroProductos R1) {
        R1.setTitle("REGISTRO DE PRODUCTOS"); 
        R1.setLocationRelativeTo(null);
        R1.jtxtCodigo.setEnabled(false);
    }
    
    public static void Estado1 (RegistroProductos R1){
        R1.jbtnConsultar.setEnabled(true);
        R1.jbtnELIMINAR.setEnabled(false);
        R1.jbtnGUARDAR.setEnabled(true);
        R1.jbtnMODIFICAR.setEnabled(false);
    }
    
    public static void Estado2(RegistroProductos R1){
        R1.jbtnConsultar.setEnabled(false);
        R1.jbtnELIMINAR.setEnabled(true);
        R1.jbtnGUARDAR.setEnabled(false);
        R1.jbtnMODIFICAR.setEnabled(true);
    }
    
    public static void LimpiarEntradas(RegistroProductos R1){
        R1.jtxtCodigo.setText("");
        R1.jtxtNombre.setText("");
        R1.jcbxCategoria.setSelectedItem("SELECCIONE");
        R1.jtxtPresent.setText("");
        R1.jtxtstock.setText("");
        R1.jtxtPrecio.setText("");
        R1.jtxtFechaVenc.setText("");
        R1.jtxtNombre.requestFocus();   
    }
}
