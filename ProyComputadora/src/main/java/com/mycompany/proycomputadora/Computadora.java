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

public class Computadora {
    private String marca, tipo, modelo;
    private Impresora impresorita;
    private Parlante parlantito;

    public Computadora() {
        this.marca="";
        this.tipo="";
        this.modelo="";
        this.impresorita=new Impresora();
        this.parlantito=new Parlante();
    }
    public Computadora(String marca, String tipo, String modelo) {
        this.marca = marca;
        this.tipo = tipo;
        this.modelo = modelo;
        this.impresorita=new Impresora();
        this.parlantito=new Parlante();
    }
    public Computadora(String marca, String tipo, String modelo, Impresora impresorita, Parlante parlantito) {
        this.marca = marca;
        this.tipo = tipo;
        this.modelo = modelo;
        this.impresorita = impresorita;
        this.parlantito = parlantito;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Marca:");
        this.marca=sc.nextLine();
        System.out.println("Tipo:");
        this.tipo=sc.nextLine();
        System.out.println("Modelo:");
        this.modelo=sc.nextLine();
        System.out.println("Desea agregar una impresora? Presios s para si");
        //if(
        System.out.println("Ingrese datos de la impresora:");
        this.impresorita.leer();
        System.out.println("Ingrese datos del Parlante:");
        this.parlantito.leer();
    }
    public void mostrar(){
        System.out.println("*****COMPUTADORA*****");
        System.out.println("MARCA:"+this.marca+" | TIPO:"+this.tipo+" | MODELO:"+this.modelo);
        this.impresorita.mostrar();
        this.parlantito.mostrar();
    }
    public boolean comparar(Computadora comp2){
        if(this.marca==comp2.marca && this.tipo==comp2.tipo && this.modelo==comp2.modelo){
            return true;
        }
        else{
            return false;
        }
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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Impresora getImpresorita() {
        return impresorita;
    }

    public void setImpresorita(Impresora impresorita) {
        this.impresorita = impresorita;
    }

    public Parlante getParlantito() {
        return parlantito;
    }

    public void setParlantito(Parlante parlantito) {
        this.parlantito = parlantito;
    }
    
}
