/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exempleutils;

import java.util.Scanner;

/**
 *
 * @author jselga
 */
public class Utils {

    private static Scanner sc = new Scanner(System.in);

    /**
     * Llegeix un enter vàlid. Si l'usuari s'equivoca, ho torna a demanar.
     *
     * @return {@code int} un enter vàlid
     */
    public static int readInt() {
        System.out.print("Introdueix un número enter: ");
        while (!sc.hasNextInt()) {
            System.out.println("Error: has d'introduir un enter.");
            sc.next(); // descarta entrada incorrecta
            System.out.print("Torna-ho a provar: ");
        }
        return sc.nextInt();
    }
    /**
     * Llegeix un enter vàlid. Si l'usuari s'equivoca, ho torna a demanar.
     *
     * @param message missatge personalitzat per mostrar a l'usuari indicant
     * quina     * dada demanem
     * @return @return {@code int} un enter vàlid
     */
    public static int readInt(String message) {
        System.out.println(message);
        while (!sc.hasNextInt()) {
            System.out.println("Error: no és un enter");
            sc.next();
        }
        return sc.nextInt();

    }

    /**
     *
     * @param message missatge personalitzat per mostrar a l'usuari indicant
     * quina
     * @param min valor mínim vàlid
     * @param max valor màxim vàlid
     * @return
     */
    public static int readInt(String message, int min, int max) {
        message = message + " [" + min + "-" + max + "]";
        int num = readInt(message);
        while (num < min || num > max) {
            System.out.println("Error: valor fora del rang (" + min + " - " + max + ")");
            num = readInt(message);
        }
        return num;
    }

}
