/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proypersona2;

import java.util.Scanner;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Estudiante extends Persona{
    private String materia;
    private double nota;
    public Estudiante(String nom, int ci, String mat, double not){
        super(nom,ci);
        this.materia=mat;
        this.nota=not;
    }
    @Override
    public void leer(){
        Scanner sc=new Scanner(System.in);
        super.leer();
        this.materia=sc.nextLine();
        this.nota=sc.nextInt();
    }
    @Override
    public void mostrar(){
        System.out.println("***MOSTRANDO DATOS CLIENTE***");
        super.mostrar();
        System.out.println("| Materia:"+this.materia+" Nota:"+this.nota+" |");
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
    
}
