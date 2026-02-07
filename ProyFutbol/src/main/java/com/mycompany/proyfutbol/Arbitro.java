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
public class Arbitro extends Persona{
    private int sueldo;
    private String nacionalidad;
    public Arbitro(){
        this.sueldo=0;
        this.nacionalidad="";
    }
    public Arbitro(String nom,String c,int ed,int sueldo, String nacionalidad) {
        super(nom,c,ed);
        this.sueldo = sueldo;
        this.nacionalidad = nacionalidad;
    }
    public void leerArbitro(){
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.println("Sueldo:");
        this.sueldo=sc.nextInt();
        sc.nextLine();
        System.out.println("Nacionalidad:");
        this.nacionalidad=sc.nextLine();
    }
    public void mostrarArbitro(){
        super.mostrar();
        System.out.println("Sueldo:"+this.sueldo+" Nacionalidad:"+this.nacionalidad);
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }
}
