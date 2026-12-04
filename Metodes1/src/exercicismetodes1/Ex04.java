package exercicismetodes1;

import java.util.Scanner;

public class Ex04 {

    public static void main(String[] args) {

        Scanner teclat = new Scanner(System.in);
        int num1, num2;

        System.out.println("Introdueixi el primer nombre: ");
        num1 = teclat.nextInt();

        System.out.println("Introdueixi el segon nombre: ");
        num2 = teclat.nextInt();

        mostrar(num1, num2);
    }

    public static void mostrar(int num1, int num2) {

        int major, menor;

        if (num1 > num2) {
            major = num1;
            menor = num2;
        } else {
            major = num2;
            menor = num1;
        }

        for (int i = menor; i <= major; i++) {
            System.out.print(i + " ");
        }

        System.out.println("");

    }

}
