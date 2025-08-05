package Modelo;

public class Usuario {
    private int idusuario;
    private String nombre;
    private String apellido;
    private String correo;
    private String contraseña;
    private String indicador;
    
    public Usuario(){this.idusuario=0;this.nombre =""; }

    public int getIdusuario()                   { return idusuario;   }
    public void setIdusuario(int idusuario)     {     this.idusuario = idusuario; }
    public String getNombre()                   {     return nombre;  }
    public void setNombre(String nombre)        {    this.nombre = nombre; }
    public String getApellido()                 {     return apellido;  }
    public void setApellido(String apellido)    {     this.apellido = apellido; }
    public String getCorreo()                   {       return correo;  }
    public void setCorreo(String correo)        {       this.correo = correo;    }
    public String getContraseña()                  { return contraseña; }
    public void setContraseña(String contraseña)   { this.contraseña = contraseña; }
    public String getIndicador()                {   return indicador;  }
    public void setIndicador(String indicador)  {   this.indicador = indicador;   }
    
    public Object[] RegistroUsuario(int numeracion){
        Object[] fila ={numeracion,idusuario,nombre,apellido,correo,contraseña};
        return fila;
}

}
