package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given natural numbers i and j (1 ≤ i < j ≤ m), and an integer matrix of size n × m, swap the i-th and j-th columns in the matrix.
*/
public class SwapColumnsInIntegerMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        int m = scanner.nextInt();
        int n = scanner.nextInt();

        int[][] arr = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        int indexFirst = scanner.nextInt();
        int indexSecond = scanner.nextInt();

        for (int i = 0; i < m; i++) {
            int temp = arr[i][indexFirst - 1];
            arr[i][indexFirst - 1] = arr[i][indexSecond - 1];
            arr[i][indexSecond - 1] = temp;
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
