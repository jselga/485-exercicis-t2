/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicismetodes1;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author david
 */
public class Ex09 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        int array[] = new int[5];
        int num;

        System.out.print("Número: ");
        num = sc.nextInt();

        for (int i = 0; i < array.length; i++) {
            array[i] = rd.nextInt(1, 6);
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        if (cercaEnVector(array, num)) {
            System.out.println("El número està dins del vector");
        } else {
            System.out.println("El número NO està dins del vector");
        }
    }

    public static boolean cercaEnVector(int[] vector, int nombre) {

        for (int i = 0; i < vector.length; i++) {
            if (nombre == vector[i]) {
                return true;
            }
        }
        return false;
    }

}
