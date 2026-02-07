/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proyzoologico;

/**
 *
 * @author Axel
 */
public class Herbivoro extends Animal{
    public Herbivoro(){
        super();
    }
    public Herbivoro(String nom, int ed, String com, double tam){
        super(nom,ed,com,tam);
        
    }
    public void rugir(){
        System.out.println("...no ruge un herbivoro");
    }
}
