/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repasoparcial;

import java.util.Scanner;

/**
 *
 * @author Eliezer
 */
public class estaciondegasolina {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        char clave;
        double litros, total=0;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese la clave de gasolina(A=magna, B=premium,C=diesel");
        clave=lector.next().toUpperCase().charAt(0);
        System.out.println("ingrese el consumo en litros");
        litros=lector.nextDouble();
        if (clave=='A'){
            total=litros*7;
        } else if(clave=='B'){
            total=litros*7.5;
        }else if(clave=='C'){
            total=litros*5;
        }else{
            System.out.println("clave invalida");
        }
    if(total>0){
        System.out.println("el total es"+total);
    }
    }
    
    
}
