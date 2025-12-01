/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica1;

import java.util.Scanner;

/**
 *
 * @author Lab3
 */
public class practica2 {
    public static void main(String[] args) {
         //Definir
          double x, a, b;
          double r1;
          Scanner leer = new Scanner(System.in);
          //Entrada
             System.out.println("::FORMULA DE X::");
             System.out.println("a");
             a = leer.nextDouble();
             System.out.println("b");
             b = leer.nextDouble();
          //Proceso
         
             x = Math.sqrt((a*a + b*b) /a);
          //Salida 
             System.out.println("x es igual" + x);
    }           
}
