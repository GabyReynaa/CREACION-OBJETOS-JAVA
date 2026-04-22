/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poo;

/**
 *
 * @author PILARES
 */
public class Poo {
 
    public static void main (String [] srgs){ //Aqui en esto debo mandar a llamar mi método 
        Persona persona1= new Persona (); //Aqui estoy instanciando mi objeto, si le quiero agregar carateristicas hacemos lo siguiente: vamos a instanciar nuestro objeto y construimos con un método.
        persona1.id= 1 ; //Cuando hacemos nuestra clase y contruirmos al poner . aparecen nuestros atributos
        persona1.nombre= "Luisa"; //Cuando hacemos nuestra clase y contruirmos al poner . aparecen nuestros atributos
        persona1.apellido="Montes"; //Cuando hacemos nuestra clase y contruirmos al poner . aparecen nuestros atributos y métodos que creamos.
        
       persona1.saludar();
      
        Persona persona2= new Persona (); 
        persona2.id= 2 ; 
        persona2.nombre= "Gaby"; 
        persona2.apellido="Reyna"; 
        
       persona2.saludar();
  } 
}
