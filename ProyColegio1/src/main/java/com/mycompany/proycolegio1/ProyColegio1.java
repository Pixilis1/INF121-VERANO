/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proycolegio1;

/**
 *
 * @author USUARIO
 */
public class ProyColegio1 {

    public static void main(String[] args) {
        Persona per1=new Persona("12345", "Juan Perez");
        /*Profesor prof1=new Profesor();
        prof1.leerProfesor();
        per1.mostrarPersona();
        prof1.mostrarProfesor();*/
        Profesor profe=new Profesor("1111","Laura","Matematicas","2222");
        profe.mostrarProfesor();
    }
}
