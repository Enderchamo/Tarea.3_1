/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Vicma
 */
public class HondaCivic extends AutoMovil { // Clase hija HondaCivic que hereda de AutoMovil.
    
public HondaCivic(String marca, String modelo, String tipoCombustible, String color){// Constructor de la clase HondaCivic.

    super(marca,modelo,tipoCombustible,color);// Llama al constructor de la clase padre (AutoMovil) para inicializar atributos.
    
    System.out.println("Este es el constructor de HondaCivic");// Muestra mensaje al crear un objeto HondaCivic.
}

    
@Override //Para sobre escribir un metodo de la clase padre.
    
public void encender(){        
System.out.println("Se ha encendido el HondaCivic");
}

@Override //Para sobre escribir un metodo de la clase padre.

public void acelerar(){
System.out.println("Se ha acelerado el HondaCivic");
}
    
}
