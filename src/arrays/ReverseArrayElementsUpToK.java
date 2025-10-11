package arrays;

import java.util.Scanner;

/*
Given an array of N elements and an integer K (1 <= K <= N),
reverse the elements of the array from index 1 to index K.
*/
public class ReverseArrayElementsUpToK {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int index = scanner.nextInt();

        for (int i = 0; i < size; i++) {
            if (i == index - 1){
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;
            }
        }
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]);
        }
    }
}
