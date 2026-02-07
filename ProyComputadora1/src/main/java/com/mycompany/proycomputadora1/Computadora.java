/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proycomputadora1;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Computadora {
    private int anioEnsamblaje;
    public Computadora(){
        this.anioEnsamblaje=0;
    }
    public Computadora(int anioEnsamblaje) {
        this.anioEnsamblaje = anioEnsamblaje;
    }
    public void leerComputadora(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Año de ensamble:");
        this.anioEnsamblaje=sc.nextInt();
    }
    public void mostrarComputadora(){
        System.out.println("***COMPUTADORA***");
        System.out.println("Año de ensamble:"+this.anioEnsamblaje);
    }
    public int getAnioEnsamblaje() {
        return anioEnsamblaje;
    }
    public void setAnioEnsamblaje(int anioEnsamblaje) {
        this.anioEnsamblaje = anioEnsamblaje;
    }
}
