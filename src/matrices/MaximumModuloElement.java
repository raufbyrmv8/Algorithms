package matrices;

import java.util.Scanner;

/*
Given an m × n matrix, find the largest element whose value is a multiple of its position's sum.
*/
public class MaximumModuloElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int secondSize = scanner.nextInt();

        int[][] arr = new int[size][secondSize];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < secondSize; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        int max = arr[0][0];
        int index_i = 0;
        int index_j = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < secondSize; j++) {
               if (arr[i][j] > max ){
                   max = arr[i][j];
                   index_i = i;
                   index_j = j;
               }
            }
        }

        System.out.print("Values: " + max + " " + index_i + " " + index_j);
    }
}
