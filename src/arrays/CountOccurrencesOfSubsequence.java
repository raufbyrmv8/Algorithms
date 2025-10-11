package arrays;

import java.util.Scanner;

/*
Given a sequence of integers, find the number of occurrences of the subsequence 1, 2, 3, ..., 10 in the sequence.
The subsequence should appear in the same order as given (i.e., consecutive elements from 1 to 10).
*/
public class CountOccurrencesOfSubsequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int counterSubSequence = 0;
        int k = 10;

        for (int i = 0; i <= size - k; i++) {
            int counter = 0;
            for (int j = 0; j < k; j++) {
                if (arr[i + j] == j + 1){
                    counter++;
                }
            }
            if (counter == 10){
                counterSubSequence++;
            }
        }

        System.out.println("Occurrences of Subsequence: " + counterSubSequence);

    }
}
