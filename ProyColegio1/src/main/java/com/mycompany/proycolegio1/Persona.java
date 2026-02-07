/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proycolegio1;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Persona {
    protected String ci;
    protected String nombre;
    
    public Persona(){
        this.ci="";
        this.nombre="";
    }
    public Persona(String c, String nom){
        this.ci=c;
        this.nombre=nom;
    }
    public void leerPersona(){
        Scanner sc=new Scanner(System.in);
        System.out.println("---LEER PERSONA---");
        System.out.println("Ci: ");
        this.ci=sc.nextLine();
        System.out.println("Nombre: ");
        this.nombre=sc.nextLine();
    }
    public void mostrarPersona(){
        System.out.println("---ostrando datos de la Persona");
        System.out.println("Ci: "+this.ci);
        System.out.println("Nombre: "+this.nombre);
    }
}
