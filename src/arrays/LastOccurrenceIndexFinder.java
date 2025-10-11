package arrays;

import java.util.Scanner;

/*
Given a sequence of integers, ask the user to enter a number.
Find the last occurrence of the entered number in the sequence and return its ordinal number (index) in the sequence.
If the number is not found in the sequence, return "Not Found".
*/
public class LastOccurrenceIndexFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int number = scanner.nextInt();
        int index = 0;
        boolean isFound = false;
        for (int i = 0; i < size; i++) {
           if (arr[i] == number){
               isFound = true;
               index = i;
           }
        }
        if (isFound){
            System.out.println("Last Occurrence Index: " + index);
        }else {
            System.out.println("Not Found");
        }
    }
}
