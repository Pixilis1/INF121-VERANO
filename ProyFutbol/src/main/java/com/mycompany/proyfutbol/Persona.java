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
public class Persona {
    protected String nombre;
    protected String ci;
    protected int edad;
    public Persona(){
        this.nombre="";
        this.ci="";
        this.edad=0;
    }

    public Persona(String nombre, String ci, int edad) {
        this.nombre = nombre;
        this.ci = ci;
        this.edad = edad;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingrese los datos de la persona");
        System.out.println("Nombre:");
        this.nombre=sc.nextLine();
        System.out.println("Carnet de Identidad:");
        this.ci=sc.nextLine();
        System.out.println("Edad:");
        this.edad=sc.nextInt();
    }
    public void mostrar(){
        System.out.println("**********Mostrando datos********");
        System.out.println("Nombre:"+ this.nombre+" Carnet de Identidad:"+this.ci+" Edad:"+this.edad);
    }
    
    public String compararEdad(Persona x){
        if(this.edad<x.edad){
            return "El Arbitro es mas joven";
        }
        else{
            return "El Jugador es mas joven";
        }
    }
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
