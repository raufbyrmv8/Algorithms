package matrices;

import java.util.Scanner;

/*
Given a rectangular matrix of size M x N, swap the columns containing the minimum and maximum elements in the matrix.
If there are multiple columns with the same minimum or maximum elements, choose the first occurrence.
*/
public class SwapColumnsWithMinimumAndMaximumElements {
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

        int min = arr[0][0];
        int max = arr[0][0];
        int minIndex = 0;
        int maxIndex = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (min > arr[i][j]){
                    min = arr[i][j];
                    minIndex = j;
                }else if (max < arr[i][j]){
                    max = arr[i][j];
                    maxIndex = j;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            int temp = arr[i][minIndex];
            arr[i][minIndex] = arr[i][maxIndex];
            arr[i][maxIndex] = temp;
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
