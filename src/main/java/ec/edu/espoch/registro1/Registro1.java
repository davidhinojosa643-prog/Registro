/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.registro1;

import ec.edu.espoch.registro1.Record.Persona;
import ec.edu.espoch.registro1.Record.Producto;

/**
 *
 * @author USER
 */
public class Registro1 {

    public static void main (String[] args){
        Persona persona = new Persona ("Jhoshue Hinojosa: ", 22);
        /*System.out.println("Data one: "+persona.name());*/
        Producto producto = new Producto ("Maiz", -20);
        producto.displeyInfo();
        
    }
}
