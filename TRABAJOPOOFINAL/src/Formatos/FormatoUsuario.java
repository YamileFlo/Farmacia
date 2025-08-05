package Formatos;
import Vista.registrousuario;
        
public class FormatoUsuario {
    public static void Presentacion(registrousuario f1){
        f1.setTitle("REGISTRO DE CLIENTES");
        f1.setLocationRelativeTo(null);
        f1.jtxtIdUsuario.setEnabled(false);
    }
    
    public static void Estado1(registrousuario f1){
        f1.jbtnRegistrar.setEnabled(true);
        f1.jbtnConsultar.setEnabled(true);
        f1.jbtnActualizar.setEnabled(false);
        f1.jbtnEliminar.setEnabled(false);
    }
    
    public static void Estado2(registrousuario f1){
        f1.jbtnRegistrar.setEnabled(false);
        f1.jbtnConsultar.setEnabled(false);
        f1.jbtnActualizar.setEnabled(true);
        f1.jbtnEliminar.setEnabled(true);
    }
    public static void LimpiarEntradas(registrousuario f1){
        f1.jtxtIdUsuario.setText("");
        f1.jtxtnombre.setText("");
        f1.jtxtapellido.setText("");
        f1.jtxtcorreo.setText("");
        f1.jpfContraseña.setText("");
        f1.jtxtnombre.requestFocus();
    }
}

