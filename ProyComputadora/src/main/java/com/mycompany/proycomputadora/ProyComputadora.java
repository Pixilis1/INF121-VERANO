/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proycomputadora;

/**
 *
 * @author USUARIO
 */
public class ProyComputadora {

    public static void main(String[] args) {
        Computadora c1=new Computadora();
        c1.mostrar();
        Computadora c2=new Computadora("Vaio","laptop","gamer");
        c2.mostrar();
        Impresora i1=new Impresora("canon","tinta");
        Parlante p1=new Parlante("sony","pequeño");
        Computadora c3=new Computadora("hp","laptop","simple",i1,p1);
        c3.mostrar();
        Computadora c4= new Computadora("asus","pc","simple",new Impresora("Patito","Tonner"), new Parlante("sony","grande"));
        c4.mostrar();
        
        //AGREGAR A LA COMPUTADORA 2 UNA IMPRESORA A TONNER, MARCA PATITO
        Impresora x=new Impresora("Patito","Tonner");
        c2.setImpresorita(x);
        c2.mostrar();
        
        //VERIFICAR SI LA IMPREORA DE LA COMPUTADORA 2 ES IGUAL A LA IMPRESORA DE 
        //LA COMPUTADORA 4
        if(c2.getImpresorita().igual(c4.getImpresorita())){
            System.out.println("Impresoras iguales");
        }
        else{
            System.out.println("Impresoras distintas");
        }
    }
}
