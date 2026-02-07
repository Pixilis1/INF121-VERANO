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
public class Carnivoro extends Animal{
    protected int cantDientes;

    public Carnivoro() {
        super();
        this.cantDientes=0;
    }

    public Carnivoro(String nom, int ed, String com, double tam, int cant) {
        super(nom, ed, com, tam);
        this.cantDientes=cant;
    }
    @Override
    public void leer(){
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.println("Cantidad de dientes: ");
        this.cantDientes=sc.nextInt();
    }
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Carnivoro");
        System.out.println("Cantidad de dientes: "+this.cantDientes);
        System.out.println("---------------------");
    }

    public int getCantDientes() {
        return cantDientes;
    }

    public void setCantDientes(int cantDientes) {
        this.cantDientes = cantDientes;
    }
    public void rugir(){
        System.out.println("...como carnivoro :)...");
    }
}
