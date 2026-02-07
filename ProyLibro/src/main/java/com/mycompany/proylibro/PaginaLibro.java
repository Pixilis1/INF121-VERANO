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
public class PaginaLibro {
    private String tamanio;
    private int numeroPag;
    public PaginaLibro(){
        this.tamanio="";
        this.numeroPag=0;
    }
    public PaginaLibro(String tamanio, int numeroPag) {
        this.tamanio = tamanio;
        this.numeroPag = numeroPag;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingrese tamanio de la pagina");
        this.tamanio=sc.nextLine();
        System.out.println("Ingrese el numero de la pagina");
        this.numeroPag=sc.nextInt();
    }
    public void mostrar(){
        System.out.println("PAGINA (tamanio: "+this.tamanio+" numero de pagina: "+this.numeroPag);
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public int getNumeroPag() {
        return numeroPag;
    }

    public void setNumeroPag(int numeroPag) {
        this.numeroPag = numeroPag;
    }
    
}
