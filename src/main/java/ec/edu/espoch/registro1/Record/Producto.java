/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.registro1.Record;

/**
 *
 * @author USER
 */
public record Producto (String name, double price){
    public Producto{
        if (price<0){
            System.out.println("No se puede ingresar valores negativos");
        }
    }
    public String displeyInfo (){
        return "Name: "+name+"Price:"+ price;
    }
}
