package com.mycompany.proypersona;

import java.util.Scanner;
public class Persona {
    protected String nombre, apellido, ci;
    public Persona(String nom, String ap, String c){
        this.nombre=nom;
        this.apellido=ap;
        this.ci=c;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Nombre: ");
        this.nombre=sc.nextLine();
        System.out.println("Apellido: ");
        this.apellido=sc.nextLine();
        System.out.println("Ci: ");
        this.ci=sc.nextLine();
    }
    public void mostrar(){
        System.out.println("----DATOS----");
        System.out.println("Nombre: "+this.nombre+" | Apellido: "+this.apellido+" | Ci: "+this.ci);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }
    
}
