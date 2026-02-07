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
public class DiscoDuro {
    private int capacidad;
    private String marca,modelo;
    public DiscoDuro(){
        this.capacidad=0;
        this.marca="";
        this.modelo="";
    }
    public DiscoDuro(int capacidad, String marca, String modelo) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.modelo = modelo;
    }
    public void leerDisDuro(){
        Scanner sc=new Scanner(System.in);
        System.out.println("***Disco Duro***");
        System.out.println("Capacidad:");
        this.capacidad=sc.nextInt();
        sc.nextLine();
        System.out.println("Marca:");
        this.marca=sc.nextLine();
        System.out.println("Modelo:");
        this.modelo=sc.nextLine();
    }
    public void mostrarDisDuro(){
        System.out.println("***Disco Duro***");
        System.out.println("Capacidad:"+this.capacidad+"| Marca:"+this.marca+"| Modelo:"+this.modelo);
    }
    public int getCapacidad() {
        return capacidad;
    }
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
