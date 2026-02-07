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
public class Libro {
    private String titulo,autor;
    private int cantidadPag;
    private Tapa tapaPrincipal;
    private Tapa contratapa;
    private PaginaLibro paginas[];
    //private PaginaLibro paginas=new PaginaLibro[this.cantidadPag];

    public Libro() {
        this.titulo="";
        this.autor="";
        this.cantidadPag=0;
        this.tapaPrincipal=new Tapa();
        this.contratapa=new Tapa();
        this.paginas=new PaginaLibro[this.cantidadPag];
    }

    public Libro(String titulo, String autor, int cantidadPag) {
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadPag = cantidadPag;
        this.tapaPrincipal=new Tapa("flexible","blanco");
        this.contratapa=new Tapa("flexible","negro");
        this.paginas=new PaginaLibro[cantidadPag];
        for(int k=0;k<this.cantidadPag;k++){
            this.paginas[k]=new PaginaLibro("Carta",k);
        }
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("*****Ingresando libro*****");
        System.out.println("Titulo: ");
        this.titulo=sc.nextLine();
        System.out.println("Autor: ");
        this.autor=sc.nextLine();
        System.out.println("Cantidad de paginas: ");
        this.cantidadPag=sc.nextInt();
        System.out.println("Tapa principal:");
        this.tapaPrincipal.leer();
        System.out.println("Contratapa:");
        this.contratapa.leer();
        for(int k=0;k<this.cantidadPag;k++){
            System.out.println("Pag"+k);
            System.out.println("Tamanio:");
            this.paginas[k].leer();
        }
    }
    public void mostrar(){
        System.out.println("Titulo: "+this.titulo);
        System.out.println("Autor: "+this.autor);
        System.out.println("Cantidad de paginas: "+this.cantidadPag);
        System.out.println("Tapa principal: "+this.tapaPrincipal);
        this.tapaPrincipal.mostrar();
        System.out.println("Contratapa: "+this.contratapa);
        this.contratapa.mostrar();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getCantidadPag() {
        return cantidadPag;
    }

    public void setCantidadPag(int cantidadPag) {
        this.cantidadPag = cantidadPag;
    }

    public Tapa getTapaPrincipal() {
        return tapaPrincipal;
    }

    public void setTapaPrincipal(Tapa tapaPrincipal) {
        this.tapaPrincipal = tapaPrincipal;
    }

    public Tapa getContratapa() {
        return contratapa;
    }

    public void setContratapa(Tapa contratapa) {
        this.contratapa = contratapa;
    }

    public PaginaLibro[] getPaginas() {
        return paginas;
    }

    public void setPaginas(PaginaLibro[] paginas) {
        this.paginas = paginas;
    }
    
}
