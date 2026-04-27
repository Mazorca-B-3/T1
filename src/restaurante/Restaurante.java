/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package restaurante;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Restaurante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Pedido pe= new Pedido(123);
        int op;
        do{
        System.out.println("que desea hacer");
        System.out.println("1. registrar plato");
        System.out.println("2. listar pedido");
        System.out.println("3. salir ");
        op=sc.nextInt();
        sc.nextLine();
        switch(op){
            case 1:
                System.out.println("nombre del plato");
                String nombre =sc.nextLine();
                System.out.println("costo de plato");
                int costo =sc.nextInt();
                System.out.println("cantidad de platos");
                int cantidad = sc.nextInt();
                pe.enlistarPlato(new Plato(nombre,costo,cantidad));
            break;
            case 2:
                System.out.println(pe.recorrenLista());
                
            break;
            case 3:
                System.out.println("saliendo");
            break;
            default:
                System.out.println("ingrese una opcion valida");
        }
       
        
        }
        while(op != 3);
   
    }
    
}
