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
public class Cliente extends Persona{
    private int nroCompra;
    private String idCliente;
    public Cliente(String nom,String ap, String ci, int nc, String ic){
        super(nom,ap,ci);
        this.nroCompra=nc;
        this.idCliente=ic;
    }
    @Override
    public void leer(){
        super.leer();
        Scanner sc=new Scanner(System.in);
        this.nroCompra=sc.nextInt();
        this.idCliente=sc.nextLine();
    }
    @Override
    public void mostrar(){
        System.out.println("--------Cliente--------");
        super.mostrar();
        
        System.out.println("Numero de compra: "+this.nroCompra+" | Id Cliente: "+this.idCliente);
    }

    public int getNroCompra() {
        return nroCompra;
    }

    public void setNroCompra(int nroCompra) {
        this.nroCompra = nroCompra;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
}
