package arrays;

import java.util.Scanner;

/*
Given a sequence of integers, check if it is in ascending order, descending order, or neither.
An ascending sequence is a sequence in which each element is greater than to the previous element.
A descending sequence is a sequence in which each element is less than to the previous element.
If none of these conditions are met, the sequence is neither ascending nor descending
*/
public class SequenceOrderChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        boolean isAscending = false;
        boolean isDescending = false;
        for (int i = 1; i < size; i++) {
            if (arr[i] > arr[i - 1]){
                isAscending = true;
            }else if(arr[i] < arr[i - 1]){
                isDescending = true;
            }
        }
        if (isAscending && !isDescending){
            System.out.println("Ascending");
        }else if (isDescending && !isAscending){
            System.out.println("Descending");
        }else {
            System.out.println("Neither");
        }
    }
}
