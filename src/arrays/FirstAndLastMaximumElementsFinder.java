package arrays;

import java.util.Scanner;

/*
You are given a sequence of integers.
Your task is to find the maximum element in the sequence and determine its first and last occurrences.
 */
public class FirstAndLastMaximumElementsFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int max = arr[0];
        int counterMaxElement = 0;
        int positionFirst = 0;
        int positionLast = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] > max){
                max = arr[i];
                counterMaxElement = 1;
                positionFirst = i;
                positionLast = i;
            } else if (arr[i] == max) {
                counterMaxElement++;
                positionLast = i;
            }
        }
        System.out.println("The maximum element is: " + max);
        System.out.println("The number of occurrences of the maximum element is: " + counterMaxElement);
        System.out.println("The position of the first maximum element is: " + positionFirst);
        System.out.println("The position of the last maximum element is: " + positionLast);
    }
}
