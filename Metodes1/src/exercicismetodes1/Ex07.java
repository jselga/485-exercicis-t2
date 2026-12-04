package exercicismetodes1;

import java.util.Scanner;


public class Ex07 {

  
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num = 0, exp = 0;
        double resultat = 0;

        System.out.println("Introdueixi un nombre: ");
        num = sc.nextInt();
        System.out.println("Introdueixi l'exponent: ");
        exp = sc.nextInt();

        resultat = calcul(num, exp);
        System.out.printf("El resultat de %d elevat a %d és %.4f.\n", num, exp, resultat);
    }
    
    
    public static double calcul(int num, int exp) {
        
        return Math.pow(num, exp);
        
    }
    
}
