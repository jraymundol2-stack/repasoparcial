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
public class sueldo15empleados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double sueldo;
        Scanner lector=new Scanner(System.in);
        for (int i=1; i<=15; i++){
            System.out.println("ingrese el sueldo");
            sueldo=lector.nextDouble();
            if (sueldo>7000){
                System.out.println("Excelente sueldo");
            }else if (sueldo>=4000 && sueldo<=7000){
                System.out.println("sueldo bueno");
            }else if (sueldo<4000)
                System.out.println("necesita un aumento");{
            }
        }
    }
    
}
