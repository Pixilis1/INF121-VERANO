/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proycolegio2;

/**
 *
 * @author Axel
 */
public class Colegio {
    private String nombre, tipo;
    private Administrativo director, secretaria, portero;
    private int numProfes, numEst;
    private Docente[] profe=new Docente[30];
    private Estudiante[] alumnos=new Estudiante[500];
    public Colegio(){
        this.nombre="Bolivar";
        this.tipo="Fiscal";
        this.director=new Administrativo("Blanca","222or","123");
    }
    public Colegio(String nom,String tipo,int np,int ne){
        this.nombre=nom;
        this.tipo=tipo;
        this.director=new Administrativo("Pedro Ramos","123lp","i-456");
        this.secretaria=new Administrativo("Blanca","222or","i-123");
        this.portero=new Administrativo("Jaunito","8888tj","i-102");
        this.numProfes=np;
        this.numEst=ne;
        this.profes=new Docente[this.numProfes];
        this.alumnos=new Estudiante[this.numEst];
        for(int k=0;k<this.numProfes;k++){
            System.out.println("Ingrese docente.............");
            Docente d=new Docente();
            d.leerDocente();
            this.profes[k]=d;
        }
        for(int k=0;k<this.numEst;k++){
            System.out.println("Ingrese Estudiante.............");
            Estudiante e=new Estudiante();
            e.leerEstudiante();
            this.alumnos[k]=e;
        }
    }
    public void leer(){
        
    }
}
