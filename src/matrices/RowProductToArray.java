package matrices;

import java.util.Scanner;

/*
Given a matrix of size n × m, calculate the product of elements in each row and create a one-dimensional
array where each element is equal to the product of the elements in the corresponding row of the matrix.
*/
public class RowProductToArray {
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
            int calculate = 1;
            for (int j = 0; j < n; j++) {
                calculate *= arr[i][j];
            }
            System.out.print(calculate + " ");
        }
    }
}
