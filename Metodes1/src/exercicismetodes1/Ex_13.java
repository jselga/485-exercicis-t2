/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ExercicisMetodes1;

import java.util.Scanner;

/**
 *
 * @author david
 */
public class Ex_13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner teclat = new Scanner(System.in);
        int num;

        System.out.println("Introdueix el número: ");
        num = teclat.nextInt();

       
        System.out.println("La suma és: " + sumaDigits(num));

    }

    public static int sumaDigits(int num) {

        int suma = 0;

        while (num != 0) {
            suma = suma + num%10;
            num = num /10;
        }
        return suma;
        
    }
    
}
