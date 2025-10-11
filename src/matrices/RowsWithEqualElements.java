package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given an integer square matrix of order n,
find the line numbers (row numbers) where all elements within each row are equal to each other.
*/
public class RowsWithEqualElements {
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
            boolean isFound = true;
            for (int j = 0; j < m - 1; j++) {
                if (arr[i][j] != arr[i][j+1]){
                    isFound = false;
                    break;
                }
            }
            if (isFound){
                System.out.print((i + 1) + " ");
            }
        }
    }
}
