
package exercicismetodes1;

import java.util.Scanner;

/**
 *
 * @author david
 */
public class Ex05b {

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
    /**
     * Retorna el doble del nombre només si el nombre és positiu En cas contrari
     * torna 0.
     *
     * @param num
     * @return si num >0 num*2 o 0 en cas contrari
     */

    public static int doble(int num) {
        if (num > 0) {
            return num * 2;
        }
        return 0;
    }

}
