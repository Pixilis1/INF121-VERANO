/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proycolegio2;

import java.util.Scanner;

/**
 *
 * @author Axel
 */
public class Estudiante extends Persona {
    private String rude, promedio;
    public Estudiante(){
        this.rude="";
        this.promedio="";
    }

    public Estudiante(String nom, String ced,String rude, String promedio) {
        super(nom,ced);
        this.rude = rude;
        this.promedio = promedio;
    }
    public void leer(){
        Scanner sc=new Scanner(System.in);
        System.out.println("");
    }
}
