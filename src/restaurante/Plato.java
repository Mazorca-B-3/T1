/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurante;

/**
 *
 * @author ASUS
 */
public class Plato {
    private String nombrePlato;
    private int costo;
    private int cantidad;
    public Plato(String nombrePlato,int costo,int cantidad )
    {
        this.nombrePlato=nombrePlato;
        this.costo=costo;
        this.cantidad=cantidad;
    }
    public String getNombre()
    {
        return this.nombrePlato;
    }
    public int getCosto()
    {
        return this.costo;
    }
    public int getCantidad()
    {
        return this.cantidad;
    }
    public String getPlato()
    {
        return this.nombrePlato + " costo " + this.costo+
                " cantidad " + this.cantidad;
    }
            
                
            
    
    
    
}
