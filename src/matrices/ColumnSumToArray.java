package matrices;

import java.util.Scanner;

/*
Given a matrix of size n × m, calculate the sum of elements in each column and create a one-dimensional
array where each element is equal to the sum of the elements in the corresponding column of the matrix.
*/
public class ColumnSumToArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();

        int[][] arr = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        int[] sum = new int[n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sum[j] += arr[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(sum[i] + " ");
        }
    }
}
