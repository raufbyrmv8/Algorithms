package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given an integer square matrix of order n, determine the line numbers (row numbers)
where the elements in each row form a sequence, which can be either strictly increasing or strictly decreasing.
*/
public class MonotonicSequencesInRows {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        int m = scanner.nextInt();

        int[][] arr = new int[m][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < m; i++) {
            boolean isIncreasing = true;
            boolean isDecreasing = true;
            for (int j = 0; j < m - 1; j++) {
                if (arr[i][j] >= arr[i][j + 1]){
                    isIncreasing = false;
                }
                if (arr[i][j] <= arr[i][j + 1]) {
                    isDecreasing = false;
                }
            }
            if(isIncreasing || isDecreasing){
                System.out.print((i + 1) + " ");
            }
        }
    }
}
