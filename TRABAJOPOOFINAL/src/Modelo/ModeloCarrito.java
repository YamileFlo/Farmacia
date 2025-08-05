
package Modelo;

public class ModeloCarrito {
    private int id;
    private String nom;
    private double precio;
    private int cant;
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrecio() {
        return precio;}

    public void setPrecio(double precio) {
        this.precio = precio;}

    public int getCant() {
        return cant; }
    public void setCant(int cant) {
        this.cant = cant;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
   
}
