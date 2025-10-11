package arrays;

import java.util.Scanner;

// Given a sequence of integers, find the minimum and maximum value of the sequence.
public class SequenceMinimumAndMaximumValueFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int min = arr[0];
        int max = arr[0];
        for (int i = 0; i < size; i++) {
            if (arr[i] > max){
                max = arr[i];
            } else if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("minimum = " + min + ", " + "maximum = " + max);
    }
}
