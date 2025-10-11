package arrays;

import java.util.Scanner;
/*
Given an array of integers of size N,
find the number of local minima and local maxima.
A local minimum is an element (except for the first and last) that is less than both of its neighbors.
A local maximum is an element (except for the first and last) that is greater than both of its neighbors.
*/
public class CountLocalMinimaAndMaxima {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int localMinima = 0;
        int localMaxima = 0;

        for (int i = 1; i < size - 1; i++) {
            if (arr[i] < arr[i - 1] && arr[i] < arr[i + 1]){
                localMinima++;
            } else if (arr[i] > arr[i -1] && arr[i] > arr[i + 1]) {
                localMaxima++;
            }
        }
        System.out.println("Local Minima: " + localMinima);
        System.out.println("Local Maxima: " + localMaxima);
    }
}
