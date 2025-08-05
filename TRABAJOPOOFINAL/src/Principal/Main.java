package Principal;
//Librearias
import Vista.*;
import Controladores.*;

public class Main {

    public static Iniciosesion r3;
    public static ControladorIniciosesion controlr3;
    
    public static void main(String[] args) {
        r3 = new Iniciosesion();
        controlr3 = new ControladorIniciosesion(r3);
        r3.setVisible(true);
    }    
}