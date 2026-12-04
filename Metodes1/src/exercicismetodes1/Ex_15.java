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
public class Ex_15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner teclat = new Scanner(System.in);
        double radi = 0, alt = 0;
        char tipusCalcul = ' ';

        System.out.print("Introdueixi radi: ");
        radi = teclat.nextDouble();
        System.out.print("Introdueixi alçada: ");
        alt = teclat.nextDouble();
        System.out.print("Què desitja calcular (a/v): ");
        tipusCalcul = teclat.next().charAt(0);
        System.out.println("");
        System.out.println(calculCilindre(radi, alt, tipusCalcul));
        
    }

    public static double calculCilindre(double radi, double alt, char opcio) {

        double volum = 0, area = 0;
        if (opcio == 'v') {
            return Math.PI * radi * radi * alt; // radio*radio es el radio al cuadrado

        } else {
            return 2 * Math.PI * radi * alt + 2 * Math.PI * radi * radi;
        }

    }

}
