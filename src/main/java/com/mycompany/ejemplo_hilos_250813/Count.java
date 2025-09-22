/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemplo_hilos_250813;

/**
 *
 * @author Mario
 */
public class Count extends Thread{
    
    @Override
    public void run(){
        String[] numbers = {"one", "two", "three", "four", "five"};
        
        for (String number : numbers) {
            System.out.println(number);
            
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                System.getLogger(Count.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}
