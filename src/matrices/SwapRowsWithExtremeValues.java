package matrices;

import java.util.Scanner;

/*
Given a matrix of size n × m, swap the row containing the element with the largest value with the row containing
the element with the smallest value. It is assumed that these elements are unique.
*/
public class SwapRowsWithExtremeValues {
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

        int index_min = 0;
        int index_max = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (min > arr[i][j]){
                    min = arr[i][j];
                    index_min = j;
                } else if (max < arr[i][j]) {
                    max = arr[i][j];
                    index_max = j;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int temp = arr[i][index_min];
                arr[i][index_min] = arr[i][index_max];
                arr[i][index_max] = temp;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
