package exercicismetodes1;

import java.util.Scanner;

public class Ex08 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num, resultat;

        System.out.println("Introdueix un nombre: ");
        num = sc.nextInt();

        resultat = sumaSenars(num);
        System.out.printf("La suma dels %d nombres senars és %d.", num, resultat);
    }

    public static int sumaSenars(int num) {
        int suma = 0;

        for (int i = 1; i <= (num * 2); i += 2) {
            suma += i;
        }
        return suma;
    }

}
