package matrices;

import java.util.Scanner;

/*
Given a matrix of size n × m, calculate the smallest element in each row and create a one-dimensional array
where each element is equal to the smallest element in the corresponding row of the matrix.
*/
public class MinimumRowValuesToArray {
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

        for (int i = 0; i < m; i++) {
            int min = arr[i][0];
            for (int j = 0; j < n; j++) {
                if (arr[i][j] < min){
                    min = arr[i][j];
                }
            }
            System.out.print(min + " ");
        }

    }
}
