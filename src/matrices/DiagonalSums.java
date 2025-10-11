package matrices;

import java.util.Scanner;

/*
Given a square matrix of order n,
find the sum of the elements on the main diagonal and the sum of the elements on the secondary diagonal.
*/
public class DiagonalSums {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();

        int[][] arr = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        int first_diagonal = 0;
        int second_diagonal  = 0;
        int length = m - 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                while (i <= j){
                    first_diagonal += arr[i][j];
                    second_diagonal += arr[i][length];
                    i++;
                    length--;
                }
            }
        }
        System.out.println(first_diagonal);
        System.out.println(second_diagonal);
    }
}
