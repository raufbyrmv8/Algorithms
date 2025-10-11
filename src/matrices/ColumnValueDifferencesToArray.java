package matrices;

import java.util.Scanner;

/*
Given a matrix of size n × m, calculate the difference between the largest and smallest element in each column and create a one-dimensional
array where each element is equal to the difference in the corresponding column of the matrix.
*/
public class ColumnValueDifferencesToArray {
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

        int[] min = new int[n];
        int[] max = new int[n];
        int[] result = new int[n];
        for (int j = 0; j < n; j++) {
            min[j] = arr[0][j];
        }
        for (int j = 0; j < n; j++) {
            max[j] = arr[0][j];
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (min[j] > arr[i][j]){
                    min[j] = arr[i][j];
                }
                else if (max[j] < arr[i][j]){
                    max[j] = arr[i][j];
                }
                result[j] = max[j] - min[j];
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
