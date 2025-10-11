package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given a two-dimensional array of size n × n,
mirror its elements relative to the secondary diagonal.
*/
public class MirrorMatrixAlongSecondaryDiagonal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int m = scanner.nextInt();

        int[][] arr = new int[m][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        for (int i = m - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
}
