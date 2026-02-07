/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proycomputadora;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Parlante {
    private String marca, tamanio;
    public Parlante(){
        this.marca="";
        this.tamanio="";
    }
    public Parlante(String mar, String tam){
        this.marca=mar;
        this.tamanio=tam;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Marca:");
        this.marca=sc.nextLine();
        System.out.println("Tipo:");
        this.tamanio=sc.nextLine();
    }
    public void mostrar(){
        System.out.println("*****PARLANTE*****");
        System.out.println("Marca:"+this.marca+" | Tamanio:"+this.tamanio);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }
    public Parlante suma(Parlante par2){
        Parlante x=new Parlante();
        x.marca=this.marca+" - "+par2.marca;
        x.tamanio=this.tamanio+" - "+par2.tamanio;
        return x;
    }
}
