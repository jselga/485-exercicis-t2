
package exercicismetodes1;

import java.util.Scanner;

public class Ex02 {

     public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num1, num2, num3;
        
               
         System.out.println("Introdueix tres nombres: ");
         num1 = sc.nextInt();
         num2 = sc.nextInt();
         num3 = sc.nextInt();
        
        System.out.println("");
        
        maxim(num1, num2, num3);
               
        
    }

    public static void maxim(int num1, int num2, int num3) {
                 
        if (num1>num2 && num1>num3)
            System.out.println("El nombre més gran és: " + num1);
            
        else if (num2>num1 && num2>num3)
            System.out.println("El nombre més gran és: " + num2);
        else
            System.out.println("El nombre més gran és: " + num3);
        
        
    }
    
}
