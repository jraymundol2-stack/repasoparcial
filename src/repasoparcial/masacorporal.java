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
public class masacorporal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        double peso,altura,imc;
        Scanner lector=new Scanner(System.in);
        
        System.out.println("ingrese su peso");
        peso=lector.nextDouble();
        System.out.println("ingrese su altura");
        altura=lector.nextDouble();
        
        imc=peso/(Math.pow(altura,2));
        System.out.println("su estado es"+imc);
        
        if (imc<16){
            System.out.println("criterio de ingreso en hospital");
        }else if (imc>=16 && imc<17){
            System.out.println("infrapeso");
    }else if (imc>=17 && imc<18){
            System.out.println("bajo peso");
    }else if(imc>=18 && imc<25){
            System.out.println("peso normal(saludable)");
    }else if(imc>=25 && imc<30){
            System.out.println("sobre peso(obesidad grado1)");
    }else if(imc>=30 && imc<35){
            System.out.println("sobre peso cronico(obesidad de grado2)");
    }else if (imc>=35 && imc<40){
            System.out.println("obesidad premorbida (obesidad de grado3)");
    }else if (imc>40){
            System.out.println("obesidad morbida (de grado4)");
    }
                
    }
    
}
