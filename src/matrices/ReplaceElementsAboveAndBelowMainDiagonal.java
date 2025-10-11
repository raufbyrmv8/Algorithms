package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given a square matrix of order N, replace all elements either above or below the main diagonal with zeros.
You should implement this replacement for both above and below the main diagonal.
*/
public class ReplaceElementsAboveAndBelowMainDiagonal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int m = scanner.nextInt();

        int[][] arr = new int[m][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        int[][] arrCopy = new int[m][m];

        System.out.println("Above the diagonal:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arrCopy[i][j] = arr[i][j];
                if (i < j){
                    arrCopy[i][j] = 0;
                }
                System.out.print(arrCopy[i][j] + " ");
            }
            System.out.println();
        }


        System.out.println();
        System.out.println("Below the diagonal:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arrCopy[i][j] = arr[i][j];
                if (i > j){
                    arrCopy[i][j] = 0;
                }
                System.out.print(arrCopy[i][j] + " ");
            }
            System.out.println();
        }


    }
}
