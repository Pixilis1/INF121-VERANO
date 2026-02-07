/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proymascota;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Mascota {
    private String nombre,tipo;
    private int energia;
    public Mascota(){
        this.nombre="";
        this.tipo="";
        this.energia=0;
    }
    public Mascota(String nombre, String tipo, int energia) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.energia = energia;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("***Ingrese datos de la mascota***");
        System.out.println("Nombre:");
        this.nombre=sc.nextLine();
        System.out.println("Tipo:");
        this.tipo=sc.nextLine();
        System.out.println("Energia:");
        this.energia=sc.nextInt();
    }
    public void mostrar(){
        System.out.println("***MOSTRANDO DATOS***");
        System.out.println("Nombre:"+this.nombre+"| Tipo:"+this.tipo+"| Energia:"+this.energia);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }
    public void alimentar(){
        if(this.energia>=0){
            if(this.energia<=80){
                this.energia+=20;
            }else{
                this.energia=100;
            }
        }else{
            System.out.println("No puedes ingresar un nro negativo para la energía");
        }
    }
    public void jugar(){
        if(this.energia>=0){
            if(this.energia<=15){
                this.energia=0;
            }else{
                this.energia-=15;
            }
        }
        else{
            System.out.println("La mascota no tiene energias :(");
        }
    }
}
