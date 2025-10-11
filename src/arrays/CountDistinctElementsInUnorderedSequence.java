package arrays;

import java.util.Scanner;
/*
Given an array of integers,
find the number of distinct elements in the array (ignoring duplicate occurrences).
*/
public class CountDistinctElementsInUnorderedSequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int counter = 0;
        for (int i = 0; i < size; i++) {
            boolean isFound = false;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]){
                    isFound = true;
                    break;
                }
            }
            if (!isFound){
                counter++;
            }
        }

        System.out.println("Distinct Elements: " + counter);
    }
}
