package exercicismetodes1;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ex03b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Mida de l'array: ");
        int mida = sc.nextInt();

        int array[] = new int[mida];

        omplirArray(array);
        mostrarArray(array);
        System.out.println("");
        maxim(array);
        mostrarArray(array);
        System.out.println("");
    }

    public static void maxim(int[] array) {
//        int[] copia = array; Si faig això array queda alterat
        int[] copia = Arrays.copyOf(array, array.length);

        Arrays.sort(copia);

        System.out.println("\nEl número més gran és: " + copia[copia.length - 1]);
    }
    public static void omplirArray(int[] array) {
        Random rd = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = rd.nextInt(1, 101);
        }
    }

    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

}
