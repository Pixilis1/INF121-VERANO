/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyzoologico;

/**
 *
 * @author USUARIO
 */
public class ProyZoologico {

    public static void main(String[] args) {
        Animal a1=new Animal("Pepito",3,"pasto",80);
        a1.mostrar();
        
        Carnivoro c1=new Carnivoro("Juanito",2,"carne",50,30);
        c1.mostrar();
        
        Herbivoro h1=new Herbivoro("Luisito",2,"hierva",60);
        h1.mostrar();
        
        Felino f1=new Felino("Nemo",3,"carne",30,25,"Plano");
        f1.mostrar();
    }
}
