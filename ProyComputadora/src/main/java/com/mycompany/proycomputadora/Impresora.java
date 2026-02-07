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
public class Impresora {
    private String marca, tipo;
    public Impresora(){
        this.marca="";
        this.tipo="";
    }
    public Impresora(String mar, String tip){
        this.marca=mar;
        this.tipo=tip;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Marca:");
        this.marca=sc.nextLine();
        System.out.println("Tipo:");
        this.tipo=sc.nextLine();
    }
    public void mostrar(){
        System.out.println("*****IMPRESORA*****");
        System.out.println("Marca:"+this.marca+" | Tipo:"+this.tipo);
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
    public boolean igual(Impresora imp2){
        if(this.marca==imp2.marca && this.tipo==imp2.tipo){
            return true;
        }
        else{
            return false;
        }
    }
}
