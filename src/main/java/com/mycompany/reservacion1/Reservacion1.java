/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reservacion1;

/**
 *
 * @author HP
 */import java.util.Scanner;
public class Reservacion1 {

    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int[][] Asientos = new int[3][4]; 
    
    System.out.print("Ingrese Fila (0 a 2): ");
        int f = scanner.nextInt();
    System.out.print("Ingrese Columna (0 a 3): ");
        int c = scanner.nextInt();
    Asientos [f][c] = 1;
    
    System.out.println("Estado de la sala");
        for (int i = 0; i < Asientos.length; i++){
            for (int j = 0; j < Asientos[i].length; j++){
                System.out.print(Asientos[i][j]);
            }
               System.out.println();
        }
        scanner.close();
        
        System.out.println("Asiento reservado");
        
   
    }
}
