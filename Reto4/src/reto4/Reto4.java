/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reto4;

import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class Reto4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        boolean encontrado= false;
        Scanner leer = new Scanner(System.in);
         String[] nombres = {
            "lalo", "Luis", "manuel", "cintia", "Pedro",
            "jona", "José", "ricardo", "Miguel", "Sofía"
        };

        System.out.println("ingrese nombre a buscar " );
        String nombre= leer.nextLine();
        
        for (int i = 0; i < nombres.length; i++) {
            if (nombre.equals(nombres[i])) {
            System.out.println("nombre encontrado");
            int n= i+1;
                System.out.println("posicion "+ n);
           encontrado=true;
            break; // salir del ciclo al encontrarlo
        }
             
        }
        if (!encontrado) {
            System.out.println("Nombre no encontrado");
        }
        
    }
    
}
