package arrays;

import java.util.Scanner;

/*
Given an array of N elements, rearrange the elements such that positive elements are placed at the beginning of the array,
and negative elements are placed at the end, preserving their original order.
*/
public class GroupPositiveAndNegativeElementsInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int negativeIndex = 0;
        int positiveIndex = 0;
        int[] positiveData = new int[size];
        int[] negativeData = new int[size];
        for (int i = 0; i < size; i++) {
            if (arr[i] < 0){
                negativeData[negativeIndex++] = arr[i];
            } else if (arr[i] > 0) {
                positiveData[positiveIndex++] = arr[i];
            }
        }

        for (int i = 0; i < negativeIndex; i++) {
            System.out.print(negativeData[i] + " ");
        }
        for (int i = 0; i < positiveIndex; i++) {
            System.out.print(positiveData[i] + " ");
        }
    }
}
