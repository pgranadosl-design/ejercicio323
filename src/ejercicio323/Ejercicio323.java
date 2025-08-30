/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio323;

import java.util.Scanner;

/**
 *
 * @author Paul Granados
 */
public class Ejercicio323 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Crear un vector 
        int i;
          Scanner lector= new Scanner(System.in);
            int [] sueldos = new int[10];
            int numero;
            int contador;
            int acumulador;
            String pregunta;
            // ingrese 10 calificaciones 
              System.out.println("Ingrese calificaciones");
               for(i=0;i<10;i++){
                  sueldos [i]=lector.nextInt();
                  
    }
               do{
           System.out.println("El quinto valor es "+sueldos[4]);    
           System.out.println("El ultimo valor es "+sueldos[9]); 
           System.out.println("El octavo valor es "+sueldos[7]);
          
            for(i=9;i>0;i--){
                    System.out.println(+sueldos[i]);
    }
            do{
            System.out.println("Que nota desea ver?");
            numero=lector.nextInt();
            acumulador=acumulador+sueldos[numero-1];
                    contador++;
              System.out.println("La nota en la posicion"+numero+"es"+sueldos[numero-1]);
                System.out.println("¿Desea seguir viendo las calificaciones?");
               pregunta=lector.next().toUpperCase();
               
    }while(pregunta.equals("SI"));
        
        System.out.println("La suma es"+acumulador);
        System.out.println("se mostraron"+contador"notas");
        promedio=acumulador/contador;
        System.out.println("El promedio es"+promedio);
}
               
