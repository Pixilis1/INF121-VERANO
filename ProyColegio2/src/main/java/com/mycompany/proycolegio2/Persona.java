/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proycolegio2;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Persona {
    private String nombre, cedula;
    public Persona(){
        this.nombre="";
        this.cedula="";
    }
    public Persona(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }
    public void leerPersona(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Nombre:");
        this.nombre=sc.nextLine();
        System.out.println("Cedula:");
        this.cedula=sc.nextLine();
    }
    public void mostrar(){
        System.out.println("Nombre:"+this.nombre+" Cedula:"+this.cedula);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
}
