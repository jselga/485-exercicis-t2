/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exempleutils;

/**
 *
 * @author jselga
 */
public class ExempleUtils {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n = Utils.readInt("Introduiex un enter");
        System.out.println("Has introduït: " + n);

        int edat = Utils.readInt("Escriu la teva edat [0-120]", 0, 120);
        System.out.println("Edat vàlida: " + edat);
        int nota = Utils.readInt("Escriu la teva nota [0-10]", 0, 10);
        System.out.println("La nota és " + nota);
    }

}
