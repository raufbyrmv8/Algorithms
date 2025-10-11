package arrays;

import java.util.Scanner;
/*
Given a sequence of integers,
count the number of even numbers that appear at even positions (0-based index) in the sequence.
 */
public class EvenNumbersInEvenPlacesCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int counter = 0;
        for (int i = 0; i < size; i++) {
            if (i % 2 == 0 && arr[i] % 2 == 0){
                counter++;
            }
        }
        System.out.println(counter);
    }
}
