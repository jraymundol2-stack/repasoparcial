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
public class calificaciones15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner lector = new Scanner(System.in);
        
        int nota;
        int cont0_40 = 0, cont41_70 = 0, cont71_100 = 0;
        int suma0_40 = 0, suma41_70 = 0, suma71_100 = 0, sumaTotal = 0;
        
        for (int i = 1; i <= 15; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            nota = lector.nextInt();
            
            sumaTotal += nota;
            
            if (nota >= 0 && nota <= 40) {
                cont0_40++;
                suma0_40 += nota;
            } else if (nota >= 41 && nota <= 70) {
                cont41_70++;
                suma41_70 += nota;
            } else if (nota >= 71 && nota <= 100) {
                cont71_100++;
                suma71_100 += nota;
            }
        }
        
        System.out.println("Notas entre 0 y 40: " + cont0_40);
        System.out.println("Notas entre 41 y 70: " + cont41_70);
        System.out.println("Notas entre 71 y 100: " + cont71_100);
        System.out.println("Suma de notas entre 0 y 40: " + suma0_40);
        System.out.println("Suma de notas entre 41 y 70: " + suma41_70);
        System.out.println("Suma de notas entre 71 y 100: " + suma71_100);
        System.out.println("Total de notas ingresadas: " + (cont0_40 + cont41_70 + cont71_100));
        System.out.println("Suma de todas las notas: " + sumaTotal);
        
        double prom71_100 = (cont71_100 > 0) ? (double)suma71_100 / cont71_100 : 0;
        double promTotal = (double)sumaTotal / 15;
        
        System.out.println("Promedio de notas entre 71 y 100: " + prom71_100);
        System.out.println("Promedio de todas las notas: " + promTotal);
    }
}
    
    
