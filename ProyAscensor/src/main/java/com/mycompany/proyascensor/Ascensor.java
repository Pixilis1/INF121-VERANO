/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proyascensor;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Ascensor {
    private int totalN,actualN,capacidadMax,cantidadPers;
    public Ascensor(){
        this.totalN=0;
        this.actualN=0;
        this.capacidadMax=0;
        this.cantidadPers=0;
    }

    public Ascensor(int totalN, int actualN, int capacidadMax, int cantidadPers) {
        this.totalN = totalN;
        this.actualN = actualN;
        this.capacidadMax = capacidadMax;
        this.cantidadPers = cantidadPers;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("************Ingresando datos*******");
        System.out.println("Total de niveles:");
        this.totalN=sc.nextInt();
        System.out.println("Nivel actual:");
        this.actualN=sc.nextInt();
        System.out.println("Capacidad maxima:");
        this.capacidadMax=sc.nextInt();
        System.out.println("Cantidad de persona:");
        this.cantidadPers=sc.nextInt();
    }
    public void mostrar(){
        System.out.println("*******MOSTRANDO DATOS**********");
        System.out.println("Total de niveles:"+this.totalN+"| Nivel actual:"+this.actualN+"| Capacidad maxima:"+this.capacidadMax+"| Cantidad de persona:"+this.cantidadPers);
    }

    public int getTotalN() {
        return totalN;
    }

    public void setTotalN(int totalN) {
        this.totalN = totalN;
    }

    public int getActualN() {
        return actualN;
    }

    public void setActualN(int actualN) {
        this.actualN = actualN;
    }

    public int getCapacidadMax() {
        return capacidadMax;
    }

    public void setCapacidadMax(int capacidadMax) {
        this.capacidadMax = capacidadMax;
    }

    public int getCantidadPers() {
        return cantidadPers;
    }

    public void setCantidadPers(int cantidadPers) {
        this.cantidadPers = cantidadPers;
    }
    public String cambiarNivel(int x){
        if(x>=0 && x<=this.totalN){
            this.actualN=x;
            return "El piso actual ahora es "+this.actualN;
        }else{
            return "Tiene que poner un piso existente";
        }
    }
    public String subirPersona(int y){
        this.cantidadPers+=y;
        int cargaActual=this.cantidadPers*100;
        if(cargaActual>=0 && cargaActual<this.capacidadMax){
            cargaActual+=y*100;
            return "La carga actual del ascensor es "+cargaActual;
        }else{
            return "Excediendo la capacidad maxima del ascensor";
        }
    }
}
