/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejemplo_hilos_250813;

/**
 *
 * @author Mario
 */
public class Ejemplo_hilos_250813 {

    public static void main(String[] args) {
        
       Conteo conteo = new Conteo();
       Count count = new Count();
       
       conteo.start();
      
       
        try {
            conteo.join();
        } catch (InterruptedException ex) {
            System.getLogger(Ejemplo_hilos_250813.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       
       
       count.start();
       
       
       
       
        
    }
}
