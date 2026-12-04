package exercicismetodes1;

import java.util.Scanner;

/**
 *
 * @author david
 */
public class Ex01 {

    public static void main(String[] args) {
                
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantes vegades vols mostrar el missatge?");
        int quantitat = sc.nextInt();
        mostrar(quantitat);
    }

    public static void mostrar(int quantitat) {

        for (int i = 0; i < quantitat; i++) {
            System.out.println("Mòdul executant-se");
        }
    }
}
