package arrays;

import java.util.Scanner;

/*
Given an array of N elements and two integers K and L,
where 1 <= K <= L <= N, reverse the elements of the array from index K to index L.
*/
public class ReverseArrayElementsFromKToL {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int indexFirst = scanner.nextInt();
        int indexSecond = scanner.nextInt();

        for (int i = 0; i < size; i++) {
            int temp = arr[indexFirst - 1];
            arr[indexFirst - 1] = arr[indexSecond - 1];
            arr[indexSecond - 1] = temp;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]);
        }
    }
}
