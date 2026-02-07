/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyfutbol;

/**
 *
 * @author USUARIO
 */
public class ProyFutbol {
    public static void main(String[] args) {
        System.out.println("Ejercicio 2 practica verano inf 121");
        Arbitro a1=new Arbitro("Pepe","123456",22,4500,"Peruano");
        Arbitro a2=new Arbitro("Juan","123456",28,4500,"Peruano");
        Arbitro a3=new Arbitro("Jaimito","123456",19,4500,"Peruano");
        a1.mostrarArbitro();
        a2.mostrarArbitro();
        a3.mostrarArbitro();
        
        Jugador j1=new Jugador("Juan","123456",28,"Delantero",10);
        Jugador j2=new Jugador("Enrique","123456",20,"Delantero",10);
        Jugador j3=new Jugador("Axel","123456",30,"Delantero",10);
        Jugador j4=new Jugador("John","123456",18,"Delantero",10);
        j1.mostrarJugador();
        j2.mostrarJugador();
        j3.mostrarJugador();
        j4.mostrarJugador();
        
        System.out.println(a1.compararEdad(j1));
        System.out.println(a1.compararEdad(j4));
        
        Jugador[] jugadoress=new Jugador[4];
        jugadoress[0]=new Jugador("Juan","123456",28,"Delantero",10);
        jugadoress[1]=new Jugador("Miki","123456",28,"Arquero",10);
        jugadoress[2]=new Jugador("Adam","123456",28,"Arquero",10);
        jugadoress[3]=new Jugador("Bryan","123456",28,"Delantero",10);
        System.out.println("Arqueros:");
        for(int i=0;i<jugadoress.length;i++){
            if(jugadoress[i].getPosicion().equals("Arquero")){
                jugadoress[i].mostrarJugador();
            }
        }
    }
}
