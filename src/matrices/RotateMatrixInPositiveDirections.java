package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given a square matrix of order N, rotate it 90, 180, or 270 degrees in the positive direction.
You should implement the rotation for each of these angles.
*/
public class RotateMatrixInPositiveDirections {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int m = scanner.nextInt();

        int[][] arr = new int[m][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        System.out.println("90 degrees: ");
        for (int i = 0; i < m; i++) {
            for (int j = m - 1; j >= 0; j--) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("180 degrees: ");


        for (int i = m - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }


        System.out.println();
        System.out.println("270 degrees: ");
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }



    }
}
