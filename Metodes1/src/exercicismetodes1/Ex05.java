
package exercicismetodes1;

import java.util.Scanner;

/**
 *
 * @author david
 */
public class Ex05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Introdueixi un valor: ");
        num = sc.nextInt();

       
        System.out.printf("El doble de %d és %d.", num, doble(num));
    }

    public static int doble(int num) {
        return num * 2;
    }

}
