/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicioparcial1;

import java.util.Scanner;

/**
 *
 * @author Jorge
 */
public class Ejercicioparcial1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector=new Scanner(System.in);
        int numero,contPar=0,contInpar=0;
        String pregunta;
        do{
        System.out.println("ingrese un numero");
        numero=lector.nextInt();
        if(numero>=0) {
        if((numero % 2)==0){
            System.out.println("el numero es par");
            
        }else {
            System.out.println("el numero es inpar");
            contPar++;
        }
        }else{
            System .out.println("no se pede evaluar");
            contInpar++;
        }
            System.out.println("desea continuar");
            pregunta=lector.next();
        }while(pregunta.equals("si"));
        System.out.println("hay"+contPar"de numeros pares");
        System.out.println("hay"+contInpar"de numeros inpares");
        int sumaCont = contPar+contInpar;
        
        System.out.println("se ingreso en total"+sumaCont);
    }
}
