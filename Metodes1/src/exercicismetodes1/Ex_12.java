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
public class Ex_12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner teclat = new Scanner(System.in);
        int num, invers;
        
        System.out.println("Introdueix el número: ");
        num = teclat.nextInt();
        
        System.out.println("El número d'ordre invers és " + invertirNumero(num));
    }
    
    public static int invertirNumero(int num) {
        
        String numero = Integer.toString(num);
        
        char[] numInvers = numero.toCharArray();
        
        numero = new String();
        numero = "";
        for (int i = numInvers.length - 1; i >= 0; i--) {
            
            numero += numInvers[i];
            
        }
        
        return Integer.parseInt(numero);
        
    }

    //No funciona pels acabats en 0
    public static int invertirNumero2(int num) {
        
        int numInvers = 0;
        
        while (num != 0) {
            numInvers = numInvers * 10;
            numInvers = numInvers + num % 10;
            num = num / 10;
        }
        return numInvers;
        
    }
    
}
