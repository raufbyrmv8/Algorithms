package arrays;

import java.util.Scanner;

/*
Given an array of integers, check if the values of array elements are symmetrical.
An array is considered symmetrical if it reads the same from left to right and from right to left.
*/
public class CheckSymmetryOfArrayElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int left = 0;
        int right = size - 1;
        boolean isMarker = true;
        while (left < right){
            isMarker = true;
            if (arr[left] != arr[right]){
                isMarker = false;
                break;
            }
            left++;
            right--;
        }
        if (isMarker){
            System.out.println("Symmetrical");
        }else {
            System.out.println("Not Symmetrical");
        }
    }
}
