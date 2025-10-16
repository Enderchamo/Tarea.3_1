/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Vicma
 */
public class AutoMovil { //Clase automovil
    private String marca;
    private String modelo;   //Atributos
    private String tipoCombustible;
    private String color;
    
    
public AutoMovil(String marca, String modelo, String tipoCombustible, String color){ //Constructor.
    this.marca = marca; //This para referenciar los atributos privados.
    this.modelo = modelo;
    this.tipoCombustible = tipoCombustible;
    this.color = color;
    System.out.println("Constructor de AutoMovil"); //Para que siempre se imprima este mensaje al iniciar una instancia.
}
    
public void setColor(String color){   //Set para usar el atributo color.
    this.color=color;   
}

public String getColor(){   //Get para obtener ese valor.
    return this.color;   
}

public void setMarca(String marca){  
    this.marca=marca;   
}

public String getMarca(){  
    return this.marca;   
}

public void setModelo(String modelo){  
    this.modelo=modelo;   
}

public String getModelo(){  
    return this.modelo;   
}

public void setTipoCombustible(String tipoCombustible){  
    this.tipoCombustible=tipoCombustible;   
}

public String getTipoCombustible(){  
    return this.tipoCombustible;   
    
}

public void encender(){  //Creacion del metodo encender.
    System.out.println("Has encencido el vehiculo");

}
public void apagar(){//Creacion del metodo apagar.
    System.out.println("Has apagado el vehiculo");
}
public void acelerar(){//Creacion del metodo acelerar.
    System.out.println("Has acelerado el vehiculo");
}
public void frenar(){//Creacion del metodo frenar.
    System.out.println("Has frenado el vehiculo");
}

public static void main(String[] args) { //Main.
        
        HondaCivic civic= new HondaCivic("Honda","Civic","Negro","gasolina"); //Instancia nueva civic.
        
        System.out.println("---------------------------------------");
        civic.encender();
        civic.acelerar();       //Invocacion de los metodos.
        civic.frenar();             
        civic.apagar();  
        
    }    
}
