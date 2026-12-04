package exercicismetodes1;

import java.util.Random;
import java.util.Scanner;

public class Ex03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        
        System.out.println("Mida de l'array: ");
        int mida = sc.nextInt();

        int array[] = new int[mida];

        for (int i = 0; i < array.length; i++) {
            array[i] = rd.nextInt(1, 101);
            System.out.print(array[i] + " ");
        }
        
        System.out.println("");
        maxim(array);
        System.out.println(array[0]);
    }

    public static void maxim(int[] array) {
        

        int mesGran = array[0];

        for (int i = 0; i < array.length; i++) {

            if (array[i] > mesGran) {
                mesGran = array[i];

            }
        }

        array[0] = -9;
        System.out.println("\nEl número més gran és: " + mesGran);
    }

}
