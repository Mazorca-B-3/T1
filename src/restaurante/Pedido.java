/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurante;

import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class Pedido {
    private int numeroPedido;
    private ArrayList<Plato> listaPlato;
    int total;

    public Pedido(int numeroPedido)
    {
        this.numeroPedido=numeroPedido;
        this.listaPlato=new ArrayList<>();
        this.total = 0;
    }
    public void enlistarPlato(Plato p)
    {
        if(validarPlato(p.getCantidad(),p.getCosto()))
        {listaPlato.add(p);
        this.total += (p.getCosto() * p.getCantidad());}
        else
            System.out.println("ingrese una cantidad valida");
        
    }
    public void enlistarPlato(String nombre, int costo, int cantidad)
    {
        if(validarPlato(cantidad,costo))
        {
            listaPlato.add(new Plato(nombre,costo,cantidad));
            this.total += costo *cantidad ;
        }
        else
        {
            System.out.println("ingrese una cantidad valida");
        }
        
    }
    
    public boolean validarPlato(int cantidad, int costo)
    {
        return cantidad>0&&costo>0;
    }
    public String recorrenLista()
    {
        StringBuilder sb = new StringBuilder();
        int indice = 0;
        sb.append("numero de pedido: ").append(this.numeroPedido).append( " ").append("\n");
        sb.append("detalles : \n");
        for(Plato p:listaPlato)
        {
        indice++;
        sb.append(indice).append(p.getPlato()).append(" ").append("\n");
        }
        sb.append("--------------------\n");
            sb.append("COSTE TOTAL: ").append(total).append("\n");
        return sb.toString();
        
    }
            
}
