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
public class Ex_14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int[] v = new int[5];
        v = omplirTaulaParells(v);

        System.out.println("El vector queda de la següent manera: ");
        for (int i = 0; i < v.length; i++) {
            System.out.print(v[i] + " ");
        }
        System.out.println("");
    }

    public static int[] omplirTaulaParells(int[] taula) {

        Scanner sc = new Scanner(System.in);
        int i = 0, num;

        while (i < taula.length) {
            System.out.print("Introdueixi número: ");
            num = sc.nextInt();
            if (num % 2 == 0) {
                taula[i] = num;
                i++;
            }
        }
        return taula;

    }

}
