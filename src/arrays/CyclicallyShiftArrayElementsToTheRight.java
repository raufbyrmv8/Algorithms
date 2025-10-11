package arrays;

import java.util.Scanner;

/*
Given an array of N elements,
cyclically shift the array elements by one position to the right.
*/
public class CyclicallyShiftArrayElementsToTheRight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int lastIndex = arr[size - 1];
        for (int i = size - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = lastIndex;
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
