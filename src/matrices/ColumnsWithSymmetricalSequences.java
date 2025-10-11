package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given an integer square matrix of order n, determine the column numbers
where the elements in each column form symmetrical sequences, also known as palindromes.
*/
public class ColumnsWithSymmetricalSequences {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        int m = scanner.nextInt();

        int[][] arr = new int[m][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }



        for (int j = 0; j < m; j++) {
            int left = 0;
            int right = m - 1;
            boolean isFound = true;

            while (left < right){
                while (arr[left][j] != arr[right][j]){
                    isFound = false;
                    break;
                }
                left++;
                right--;
            }
            if (isFound){
                System.out.print(j + 1);
            }
        }
    }
}
