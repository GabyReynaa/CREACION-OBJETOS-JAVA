/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poo;

/**
 *
 * @author PILARES
 */
public class Persona {
       //Atributos de la primera clase: Persona
    int id;
    String nombre;
    String apellido; 
    
    //Método constructor de la clase, para generarlo utilizamos alt e insert.
    public Persona(){
    }

    //Método constructor
    //Agregamos un método constructos de la clase persona
    public void saludar() {
        //Después del public void debo poner el método, la accion que hará mi objeto
        System.out.println("Hola mi nombre es "+nombre+" ,mucho gusto en conocerte :)");
    }
}
