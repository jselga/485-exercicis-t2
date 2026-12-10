/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exempleestructures;

import java.util.Scanner;

/**
 *
 * @author jselga
 */
public class ExempleEstructures {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }

    public static int[] llegirDades() {
        int[] dades = new int[2];
        Scanner sc = new Scanner(System.in);
        System.out.println("Edat: ");
        dades[0] = sc.nextInt();
        System.out.println("Alçada: ");
        dades[1] = sc.nextInt();
        return dades;
    }

    public static Persona llegirDadesPersona() {
        Persona p = new Persona();
        return p;
    }



}
