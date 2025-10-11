package arrays;

import java.util.Scanner;

import static java.lang.Math.abs;

/*
Given an array of integers and a number x,
find and print whether x is closest to the minimum value in the array,
the maximum value, or the arithmetic mean of the array.
*/
public class ClosestValueToMinMaxAndMean {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int index = scanner.nextInt();


        int max = arr[0];
        int min = arr[0];
        int mean = 0;
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += arr[i];
            if (max < arr[i]){
                max = arr[i];
            } else if (min > arr[i]) {
                min = arr[i];
            }
            mean = sum / size;
        }
        int min_x = abs(index - min);
        int max_y = abs(index - max);
        int mean_z = abs(index - mean);
        if(min_x < max_y && min_x < mean_z){
            System.out.println("Minimum");
        }else if(max_y < min_x && max_y < mean_z){
            System.out.println("Maximum");
        }else if(mean_z < min_x && mean_z < max_y){
            System.out.println("Mean");
        }
    }
}
