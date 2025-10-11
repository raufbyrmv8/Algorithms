package arrays;

import java.util.Scanner;
/*
Given a sequence of integers, find the length of the largest ascending portion in the sequence.
An ascending portion is a subsequence in which each element is greater than the previous element.
*/
public class LengthOfLargestAscendingPortion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int length = 0;
        int counterAscending = 0;
        for (int i = 1; i < size; i++) {
            if (arr[i] > arr[i - 1]){
                counterAscending++;
                if (counterAscending > length){
                    length = counterAscending;
                }
            }else {
                counterAscending = 0;
            }
        }
        System.out.println("Length of Largest Ascending Portion: " + length);
    }
}
