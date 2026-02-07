/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proyzoologico;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Felino extends Carnivoro{
    private String tipGarra;
    public Felino(){
        super();
        this.tipGarra="";
    }
    public Felino(String nom, int ed, String com, double tam, int cant, String tipGarra){
        super(nom, ed, com, tam, cant);
        this.tipGarra=tipGarra;
    }
    @Override
    public void leer(){
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.println("Tipo de garra: ");
        this.tipGarra=sc.nextLine();
    }
    @Override
    public void mostrar(){
        super.rugir();
        System.out.println("Felino");
        System.out.println("Tipo de garra: "+this.tipGarra);
        System.out.println("---------------");
    }

    public String getTipGarra() {
        return tipGarra;
    }

    public void setTipGarra(String tipGarra) {
        this.tipGarra = tipGarra;
    }
    public void rugir(){
        System.out.println("...ruge como felino");
    }
}
