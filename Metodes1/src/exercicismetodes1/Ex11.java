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
public class Ex11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner teclat = new Scanner(System.in);
        int opcio;
        double celsius, fahrenheit;

        System.out.println("======= Menu Principal =======");
        System.out.println("1. Celsius a Fahrenheit.");
        System.out.println("2. Fahrenheit a Celsius.");
        System.out.println("Opció: ");
        opcio = teclat.nextInt();

        switch (opcio) {
            case 1:
                System.out.println("\nIntrodueix els Celsius: ");
                celsius = teclat.nextDouble();
                fahrenheit = celsiusAFahrenheit(celsius);
                System.out.printf("El resultat és %f.", fahrenheit);
                break;
            case 2:
                System.out.println("\nIntrodueix els Fahrenheit: ");
                fahrenheit = teclat.nextDouble();
                celsius = fahrenheitACelsius(fahrenheit);
                System.out.printf("El resultat és %f.", celsius);
                break;
        }

    }        

    public static double celsiusAFahrenheit(double celsius) {
        return (9.0 / 5.0) * celsius + 32;
    }

    public static double fahrenheitACelsius(double fahrenheit) {

        return (5.0 / 9.0) * (fahrenheit - 32);
        
    }
    
}
