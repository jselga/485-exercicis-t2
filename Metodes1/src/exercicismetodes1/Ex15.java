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
public class Ex15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner teclat = new Scanner(System.in);
        double radi = 0, alt = 0;
        char tipusCalcul = ' ';
        double resultat;

        System.out.print("Introdueixi radi: ");
        radi = teclat.nextDouble();
        System.out.print("Introdueixi alçada: ");
        alt = teclat.nextDouble();
        System.out.print("Què desitja calcular (a/v): ");
        tipusCalcul = teclat.next().charAt(0);
        System.out.println("");
        if (calculCilindre(radi, alt, tipusCalcul) <= 0) {
            System.out.println("L'operació no és vàlida per opció incorrecte o valors 0");
        } else {
            System.out.println(calculCilindre(radi, alt, tipusCalcul));
        }

        System.out.println();
        
    }

    /**
     * Calcula l'àrea o el volum d'un cilindre donat el radi i l'alçada
     *
     * @param radi {@code double > 0}
     * @param alt {@code double > 0}
     * @param opcio {@code char 'a'} per area i {@code char 'v'} per volum
     * @return area o volum del cilindre si l'opció és correcte o -1 en cas
     * contrari
     */

    public static double calculCilindre(double radi, double alt, char opcio) {

        double volum = 0, area = 0;
        if (opcio == 'v') {
            return Math.PI * radi * radi * alt; // Math.pow(radi,2)

        } else if (opcio == 'a') {
            return 2 * Math.PI * radi * alt + 2 * Math.PI * radi * radi;
        } else {

            return -1;
        }

    }

}
