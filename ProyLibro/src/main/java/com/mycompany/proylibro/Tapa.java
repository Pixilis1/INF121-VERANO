/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proylibro;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Tapa {
    private String tipo,color;

    public Tapa(){
        this.tipo="";
        this.color="";
    }
    public Tapa(String tipo, String color) {
        this.tipo = tipo;
        this.color = color;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        //System.out.println("-----INGRESANDO TAPA-----");
        System.out.println("Ingrese tipo de tapa");
        this.tipo=sc.nextLine();
        System.out.println("Ingrese color de tapa");
        this.color=sc.nextLine();
    }
    public void mostrar(){
        System.out.println("TAPA (tipo: "+this.tipo+" color: "+this.color+")");
        System.out.println("");
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
}
