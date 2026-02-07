/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proypersona;

/**
 *
 * @author USUARIO
 */
public class ProyPersona {

    public static void main(String[] args) {
        Persona p1=new Persona("Axel","Quispe","14913647");
        p1.mostrar();
        
        Cliente c1=new Cliente("John","Quispe","14913648",8,"123");
        c1.mostrar();
        
        Jefe j1=new Jefe("Esperanza","Alvarez","987654","Miraflores","ZZZZ");
        j1.mostrar();
        //==========
        Persona[] personas=new Persona[3];
        personas[0]=new Persona("Axel","Quispe","14913647");
        personas[1]=new Persona("John","Quispe","14913647");
        personas[2]=new Persona("Miky","Quispe","14913647");
        for(int i=0;i< personas.length;i++){
            personas[i].mostrar();
        }
    }
}
