package Modelo;

public class RegistrodeProductos {
    private int idproducto;
    private String nombre;
    private String categoria;
    private String presentacion;
    private int stock;
    private double precio;
    private String fecha_venc;
    String indicador;
    
    //metodos getter and setter
    public String getNombre()                        {return nombre;}
    public void setNombre(String nombre)             {this.nombre = nombre;}
    public String getCategoria()                     {return categoria;}
    public void setCategoria(String categoria)       {this.categoria = categoria;}
    public String getPresentacion()                  {return presentacion;}
    public void setPresentacion(String presentacion) {this.presentacion = presentacion;} 
    public int getIdproducto()                       {return idproducto;}
    public void setIdproducto(int codigo)            {this.idproducto = codigo;}
    public int getStock()                            {return stock;}
    public void setStock(int stock)                  {this.stock = stock;}
    public double getPrecio()                        {return precio;}
    public void setPrecio(double precio)             {this.precio = precio;}
    public String getFecha_venc()                    {return fecha_venc;}
    public void setFecha_venc(String fecha_venc)     {this.fecha_venc = fecha_venc;}    
    public String getIndicador()                     {return indicador;}
    public void setIndicador(String indicador)       {this.indicador = indicador;}
    
    
    public Object[] RegistrarDatos(int numeracion){
        Object[] fila = {numeracion,idproducto,getNombre(),categoria,getPresentacion(),
                         stock,precio,getFecha_venc()};
        return fila;
    }
}
