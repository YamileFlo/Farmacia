package Modelo;

public class ReporteVentas {
    private int idventa;
    private int idusuario;
    private String serienume_comprobante;
    private String nombre;
    private String apellidos;
    private String FechaVenta;
    private float preciototal;
    
    public ReporteVentas(){}
    
    public int getIdventa()                                            {return idventa;}
    public void setIdventa(int idventa)                                {this.idventa = idventa;}
    public int getIdusuario()                                          {return idusuario;}
    public void setIdusuario(int idusuario)                            {this.idusuario = idusuario;}
    public String getSerienume_comprobante()                           {return serienume_comprobante;}
    public void setSerienume_comprobante(String serienume_comprobante) {this.serienume_comprobante = serienume_comprobante;}
    public String getNombre()                                          {return nombre;}
    public void setNombre(String nombre)                               {this.nombre = nombre;}
    public String getApellidos()                                       {return apellidos;}
    public void setApellidos(String apellidos)                         {this.apellidos = apellidos;}
    public String getFechaVenta()                                      {return FechaVenta;}
    public void setFechaVenta(String FechaVenta)                       {this.FechaVenta = FechaVenta;}
    public float getPreciototal()                                      {return preciototal;}
    public void setPreciototal(float preciototal)                      {this.preciototal = preciototal;}
    
   public Object[] ReportedeVentas(){
       Object[] fila = {idventa,idusuario,getSerienume_comprobante(),getNombre()+" "+getApellidos(),getFechaVenta(),preciototal};
       return fila;
    }
}
