package arrays;

import java.util.Scanner;

/*
Given a non-decreasing sequence of integers,
find the number of distinct elements in the sequence.
*/
public class CountDistinctElementsInNondecreasingSequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int counter = 1;
        for (int i = 0; i < size - 1; i++) {
            if (arr[i] != arr[i+1]){
                counter++;
            }
        }
        System.out.println(counter);
    }
}
