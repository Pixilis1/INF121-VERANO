/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proyfutbol;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Jugador extends Persona{
    private String posicion;
    private int nroJugador;
    public Jugador(){
        this.posicion="";
        this.nroJugador=0;
    }

    public Jugador(String nom,String c,int ed,String posicion, int nroJugador) {
        super(nom,c,ed);
        this.posicion = posicion;
        this.nroJugador = nroJugador;
    }
    public void leerJugador(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Posicion del jugador:");
        this.posicion=sc.nextLine();
        System.out.println("Nro del Jugador:");
        this.nroJugador=sc.nextInt();
    }
    public void mostrarJugador(){
        super.mostrar();
        System.out.println("Posicion del Jugador:"+this.posicion+" Nro del Jugador:"+this.nroJugador);
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public int getNroJugador() {
        return nroJugador;
    }

    public void setNroJugador(int nroJugador) {
        this.nroJugador = nroJugador;
    }
}
