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
public class Animal {
    protected String nombre;
    protected int edad;
    protected String comida;
    protected double tamanio;
    
    public Animal(){
        this("",0,"",0);
        
    }
    public Animal(String nom, int ed, String com, double tam){
        this.nombre=nom;
        this.edad=ed;
        this.comida=com;
        this.tamanio=tam;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Nombre: ");
        this.nombre=sc.nextLine();
        System.out.println("Edad: ");
        this.edad=sc.nextInt();
        System.out.println("Comida: ");
        this.comida=sc.nextLine();
        System.out.println("Tamaño: ");
        this.tamanio=sc.nextDouble();
    }
    public void mostrar(){
        System.out.println("Animal");
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
        System.out.println("Comida: "+this.comida);
        System.out.println("Tamanio: "+this.tamanio);
        System.out.println("----------------");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getComida() {
        return comida;
    }

    public void setComida(String comida) {
        this.comida = comida;
    }

    public double getTamanio() {
        return tamanio;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }
    public void rugir(){
        System.out.println("Rugiendo...");
    }
}
