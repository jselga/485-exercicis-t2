/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicismetodes1;

import java.util.Scanner;

/**
 *
 * @author david
 */
public class Ex06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner SC = new Scanner(System.in);
        int num;

        System.out.println("Introdueixi un valor: ");
        num = SC.nextInt();

        if (esParell(num)) {
            System.out.println("El nombre és parell!");
        } else {
            System.out.println("No es parell");
        }
    }

    public static boolean esParell(int num) {
        return num % 2 == 0;
    }

}
