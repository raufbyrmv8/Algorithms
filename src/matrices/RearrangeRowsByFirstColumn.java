package matrices;

import java.util.Scanner;

/*
Given a two-dimensional array, rearrange the rows so
that the elements in the first column are ordered in non-descending order (ascending order).
*/
public class RearrangeRowsByFirstColumn {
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

        for(int i = 0; i < m - 1; ++i){
            for(int j = i + 1; j < m; ++j){
                if (arr[i][0] > arr[j][0]){
                    for (int k = 0; k < n; k++) {
                        int temp = arr[i][k];
                        arr[i][k] = arr[j][k];
                        arr[j][k] = temp;
                    }
                }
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
