/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyexception;

/**
 *
 * @author USUARIO
 */
public class ProyException {

    public static void main(String[] args) {
        int a,b;
        a=5;b=0;
        System.out.println(divicion(a,b));
    }

    private static double divicion(int a, int b) {
        try{
            return a/b;
        }
        catch(ArithmeticException exc){
            System.out.println("ERROR NO SE PUEDE..."+exc.toString());
            return 0;
        }
    }
}
