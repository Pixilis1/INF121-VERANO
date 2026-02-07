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
public class Profesor extends Persona {
    private String especialidad;
    private String item;
    
    public Profesor(){
        super();
        this.especialidad="";
        this.item="";
    }
    public Profesor(String ci, String nom, String esp, String item){
        super(ci, nom);
        this.especialidad=esp;
        this.item=item;
    }
    public void leerProfesor(){
        Scanner sc=new Scanner(System.in);
        this.leerPersona();
        System.out.println("---LEER DATOS PROPIOS DEL PROFESOR---");
        System.out.println("Especialidad");
        this.especialidad=sc.nextLine();
        System.out.println("Item");
        this.item=sc.nextLine();
    }
    public void mostrarProfesor(){
        System.out.println("----------------------");
        this.mostrarPersona();
        System.out.println("ESPECIALIDAD: "+this.especialidad);
        System.out.println("ITEM: "+this.item);
        System.out.println("----------------------");
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }
    
    public double calcularHonorarios(){
        double sueldo=0;
        if(this.especialidad=="Matematicas"){
            sueldo=3500;
        }
        if(this.especialidad=="Sociales"){
            sueldo=3400;
        }
        if(this.especialidad=="Artes"){
            sueldo=300;
        }
        return sueldo;
    }
}
