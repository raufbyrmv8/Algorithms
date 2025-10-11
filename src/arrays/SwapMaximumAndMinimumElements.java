package arrays;

import java.util.Scanner;

/*
Given an array of integers,
find the maximum and minimum elements in the array and then swap their positions.
*/
public class SwapMaximumAndMinimumElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int min = arr[0];
        int max = arr[0];
        int indexMin = 0;
        int indexMax = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] > max){
                max = arr[i];
                indexMax = i;
            } else if (arr[i] < min) {
                min = arr[i];
                indexMin = i;
            }

        }
        int temp = arr[indexMax];
        arr[indexMax] = arr[indexMin];
        arr[indexMin] = temp;

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
