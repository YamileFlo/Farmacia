package Modelo;

public class ModeloProductos {

    private String idproducto;
    private String nombre;
    private String categoria;
    private String presentacion;
    private int stock;
    private double precio;
    private String fecha_venc;
    private String tipo;

    public ModeloProductos(String idproducto, String nombre, String categoria, String presentacion, int stock, double precio, String fecha_venc, String tipo) {
        this.idproducto = idproducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.presentacion = presentacion;
        this.stock = stock;
        this.precio = precio;
        this.fecha_venc = fecha_venc;
        this.tipo = tipo;
    }
    
  

    public ModeloProductos() {
    }

    public String getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(String idproducto) {
        this.idproducto = idproducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFecha_venc() {
        return fecha_venc;
    }

    public void setFecha_venc(String fecha_venc) {
        this.fecha_venc = fecha_venc;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    
    

}
