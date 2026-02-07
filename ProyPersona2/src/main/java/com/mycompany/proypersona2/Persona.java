/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proypersona2;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Persona {
    private String nombre;
    private int ci;
    public Persona(String nom,int ci){
        this.nombre=nom;
        this.ci=ci;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        this.nombre=sc.nextLine();
        this.ci=sc.nextInt();
    }
    public void mostrar(){
        System.out.println("*****DATOS*****");
        System.out.println("|Nombre:"+this.nombre+" | Ci:"+this.ci+" |");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCi() {
        return ci;
    }

    public void setCi(int ci) {
        this.ci = ci;
    }
    
}
