/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.proypersona;

/**
 *
 * @author Axel
 */
import java.util.Scanner;
public class Jefe extends Persona{
    private String sucursal, tipo;
    public Jefe(String nom, String ap, String ci, String suc, String tip){
        super(nom,ap,ci);
        this.sucursal=suc;
        this.tipo=tip;
    }
    @Override
    public void leer(){
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Sucursal: ");
        this.sucursal=sc.nextLine();
        System.out.print("Tipo: ");
        this.tipo=sc.nextLine();
    }
    @Override
    public void mostrar(){
        System.out.println("------JEFE-------");
        super.mostrar();
        System.out.println("Sucursal: "+this.sucursal+" | Tipo: "+this.tipo);
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
}
