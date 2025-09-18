/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reto3;

import java.util.Scanner;

/** programa que pide una opcion segun la opcion
 * saluda o se despide y en el casi de precionar salida, finaliza
 * el progra,a 
 *
 * @author hector alejandro 
 */
public class Reto3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer=new Scanner(System.in);
        byte opc;
        byte x=1;
        do {
            System.out.println("OPCION 1 SALUDO ");
            System.out.println("OPCION 2 DESPEDIDA ");
            System.out.println("OPCION 3 SALIR.....");
            System.out.println("SELECCIONE UNA OPCION..");
            opc = leer.nextByte();
            
            switch(opc){
                case 1:
                 System.out.println(mensaje(opc));
                    break;
                case 2:
                    System.out.println(mensaje(opc));
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
            }
        }
        while (opc!=3);
    }
    public static  String mensaje(byte op){
        if (op==1){
            return "Hola guapo";
        }
        else if (op==2){
            return "bye, adios, hasta luego";
        }
      
        else {
            return "opcion no valida";
        }
    }
    
}
