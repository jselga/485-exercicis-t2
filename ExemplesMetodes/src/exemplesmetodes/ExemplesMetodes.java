/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exemplesmetodes;

/**
 *
 * @author jselga
 */
public class ExemplesMetodes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int resultat = 0;
        dadesCompanyia();
        suma(3, 5);
        resultat = resta(6, 4);

        System.out.println("Resultat Resta: " + resultat);

    }

    public static void dadesCompanyia() {
        System.out.println("Companyia Carles Vallbona");
        System.out.println("C. de les Moreres, 14");
        System.out.println("08526 Granollers");
    }
    public static void suma(int a, int b) {
        System.out.println("Suma: " + (a + b));
    }

    public static int resta(int a, int b) {
        int resultat = 0;
        resultat = a - b;
        return resultat;


    }


}
