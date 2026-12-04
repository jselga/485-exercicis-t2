/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicismetodes1;

import java.util.Random;

/**
 *
 * @author david
 */
public class Ex10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Random rdn = new Random();
        int primitiva[] = new int[6];
        int aposta[] = new int[6];
        int encerts = 0;

        System.out.println("La seva aposta és: ");
        for (int i = 0; i < primitiva.length; i++) {
            primitiva[i] = rdn.nextInt(5);
            System.out.print(primitiva[i] + " ");
        }

        System.out.println("\n\nLa combinació guanyadora és: ");
        for (int i = 0; i < aposta.length; i++) {
            aposta[i] = rdn.nextInt(5);
            System.out.print(aposta[i] + " ");
        }

        encerts = primitiva(primitiva, aposta);
        System.out.println("\nTé " + encerts + " encerts\n");
        
    }

    public static int primitiva(int[] aposta, int[] premiat) {

        int encerts = 0;
        boolean trobat;
        for (int i = 0; i < aposta.length; i++) {
            trobat = false;
            for (int j = 0; j < premiat.length && !trobat; j++) {
                if (aposta[i] == premiat[j]) {
                    encerts++;
                    trobat = true;
                }
            }
        }
        return encerts;
    }

}
