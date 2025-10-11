package arrays;

import java.util.Scanner;
/*
Given a sequence of integers, check if it forms a geometric progression.
A geometric progression is a sequence of numbers in which the ratio between any two consecutive terms is constant.
*/
public class GeometricProgressionChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        float result = (float) arr[1] / arr[0];
        boolean isFound = false;
        for (int i = 1; i < size; i++) {
            if ((float) arr[i] / arr[i - 1] == result){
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
