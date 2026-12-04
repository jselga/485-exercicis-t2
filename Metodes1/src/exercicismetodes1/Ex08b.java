package exercicismetodes1;

import java.util.Scanner;

public class Ex08b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num, resultat;

        System.out.println("Introdueix un nombre: ");
        num = sc.nextInt();

        resultat = sumaSenarsFins(num);
        System.out.printf("La suma dels %d nombres senars és %d.\n", num, resultat);
    }

    /**
     * Suma tots els senars fins un a un numero determinat
     *
     * @param num
     * @return
     */

    public static int sumaSenarsFins(int num) {
        int suma = 1;
        for (int i = 1; i < num; i++) {
            suma += 2;

        }
        return suma;
    }

}
