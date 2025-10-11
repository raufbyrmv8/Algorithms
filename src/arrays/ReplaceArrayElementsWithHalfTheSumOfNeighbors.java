package arrays;

import java.util.Scanner;

/*
Given an array of N elements,
replace each element (except the first and last) with half the sum of its neighboring elements.
*/
public class ReplaceArrayElementsWithHalfTheSumOfNeighbors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        float[] arr = new float[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        float[] newArr = new float[size];
        for (int i = 1; i < size - 1; i++) {
           newArr[0] = arr[0];
           newArr[i] = arr[i];
           float newValue = (arr[i - 1] + arr[i + 1]) / 2.0f;
           newArr[i] = newValue;
           newArr[size - 1] = arr[size - 1];
        }
        for (int i = 0; i < size; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}
