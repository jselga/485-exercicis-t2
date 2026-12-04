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
public class Ex10b {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Random rdn = new Random();
        int primitiva[] = new int[6];
        int aposta[] = new int[6];
        int encerts = 0;

        System.out.println("La seva aposta és: ");
        aposta = ompleiMostraVector(6, 49);

        System.out.println("\n\nLa combinació guanyadora és: ");
        primitiva = ompleiMostraVector(6, 49);

        encerts = encertsPrimitiva(aposta, primitiva);
        System.out.println("Té " + encerts + " encerts\n");

    }

    public static int encertsPrimitiva(int[] aposta, int[] premiat) {
        int encerts = 0;
        boolean trobat;
        for (int i = 0; i < aposta.length; i++) {
            int j = 0;
            trobat = false;
            while (j < premiat.length && !trobat) {
                if (aposta[i] == premiat[j]) {
                    encerts++;
                    trobat = true;
                }
                j++;
            }
        }
        return encerts;
    }

    public static int[] ompleiMostraVector(int tam, int maxnum) {
        int vector[];
        Random rdn = new Random();
        vector = new int[tam];

        for (int i = 0; i < vector.length; i++) {

            vector[i] = rdn.nextInt(1, maxnum + 1);
            System.out.print(vector[i] + " ");
        }
        System.out.println();
        return vector;
    }
        


}
