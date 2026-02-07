/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proymascota;

/**
 *
 * @author USUARIO
 */
public class ProyMascota {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Mascota m1=new Mascota("Pipo","Pastor Aleman",35);
        Mascota m2=new Mascota("Edna","Husqui",55);
        m1.mostrar();
        m2.mostrar();
        
        m1.jugar();
        m1.jugar();
        m2.alimentar();
        m1.mostrar();
        m2.mostrar();
        
        m1.jugar();
        m2.alimentar();
        m2.alimentar();
        m1.mostrar();
        m2.mostrar();
    }
}
