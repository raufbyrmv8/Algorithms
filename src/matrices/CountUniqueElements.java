package matrices;

import java.util.Scanner;

/*
The first line contains two integers, m and n, separated by a space.
The next m lines each contain n integers, representing the matrix.
*/
public class CountUniqueElements {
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

        int counter = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
               boolean isFound = false;
                for (int k = 0; k < m; k++) {
                    for (int l = 0; l < n; l++) {
                       if (k < i || (k == i && l < j) ){
                           if (arr[i][j] == arr[k][l]){
                               isFound = true;
                               break;
                           }
                       }
                    }
                }
                if (!isFound){
                    counter++;
                }
            }
        }
        System.out.println(counter);
    }
}
