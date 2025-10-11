package arrays;

import java.util.Scanner;

/*
Given a sequence of integers,
find the length of the section with the maximum number of consecutive zeros.
*/
public class MaximumLengthOfConsecutiveZeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int lengthZero = 0;
        int counter = 0;

        for (int i = 0; i < size; i++) {
           if (arr[i] == 0){
               counter++;
           }else {
               if (counter > lengthZero){
                   lengthZero = counter;
               }
               counter = 0;
           }
        }

        System.out.println("Length of Maximum Consecutive Zeros: " + lengthZero);
    }
}
