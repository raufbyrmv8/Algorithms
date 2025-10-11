package arrays;

import java.util.Scanner;

/*
Given a sequence of integers, check if it forms an arithmetic progression.
An arithmetic progression is a sequence of numbers in which the difference between any two consecutive terms is constant.
*/
public class ArithmeticProgressionChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }


        int firstIndex = arr[0];
        int secondIndex = arr[1];

        int length = secondIndex - firstIndex;
        boolean isFound = false;
        for (int i = 1; i < size; i++) {
            if (arr[i] - arr[i - 1] == length){
                isFound = true;
            }else {
                isFound = false;
                break;
            }
        }
        if (isFound){
            System.out.println("Yes");
        }else {
            System.out.println("No");
        }
    }
}
