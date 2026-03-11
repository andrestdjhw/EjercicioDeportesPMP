/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2_parcial2;

/**
 *
 * @author danny
 */
public class Ejercicio2_Parcial2 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            
            public void run(){
                new Menu().setVisible(true);
            }
        
        }
        
        );
    }
}
