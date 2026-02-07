/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyascensor;

/**
 *
 * @author USUARIO
 */
public class ProyAscensor {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Ascensor a1=new Ascensor(10,0,800,3);
        a1.mostrar();
        a1.cambiarNivel(3);
        a1.mostrar();
        
        
        //System.out.println(a1.cambiarNivel(12));
        //a1.mostrar();
        
        //System.out.println(a1.subirPersona(8));
        //a1.mostrar();
        
        System.out.println(a1.subirPersona(4));
        a1.mostrar();
    }
}
