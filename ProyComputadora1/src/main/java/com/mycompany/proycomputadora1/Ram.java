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
public class Ram {
    private int capacidad;
    private String marca,tipo;
    public Ram(){
        this.capacidad=0;
        this.marca="";
        this.tipo="";
    }
    public Ram(int capacidad, String marca, String tipo) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.tipo = tipo;
    }
    public void leerRam(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Capacidad:");
        this.capacidad=sc.nextInt();
        sc.nextLine();
        System.out.println("Marca:");
        this.marca=sc.nextLine();
        System.out.println("Tipo:");
        this.tipo=sc.nextLine();
    }
    public void mostrarRam(){
        System.out.println("****RAM****");
        System.out.println("Capacidad:"+this.capacidad+"| Marca:"+this.marca+"| Tipo:"+this.tipo);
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
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
