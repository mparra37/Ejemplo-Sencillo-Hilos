/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemplo_hilos_250813;

/**
 *
 * @author Mario
 */
public class Conteo extends Thread{
    
    
    @Override
    public void run(){
        String numeros[] = {"uno", "dos", "tres", "cuatro", "cinco"};
        
        for (String numero : numeros) {
            System.out.println(numero);
            
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                System.getLogger(Conteo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}
