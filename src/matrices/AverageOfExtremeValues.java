package matrices;

import java.util.Locale;
import java.util.Scanner;

/*
Given a matrix of size n × m, calculate the arithmetic average of the largest and smallest values in the matrix.
*/
public class AverageOfExtremeValues {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int m = scanner.nextInt();
        int n = scanner.nextInt();

        double[][] arr = new double[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = scanner.nextDouble();
            }
        }

        double min = arr[0][0];
        double max = arr[0][0];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (min > arr[i][j]){
                    min = arr[i][j];
                } else if (max < arr[i][j]) {
                    max = arr[i][j];
                }
            }
        }

        double result = (max + min) / 2.0;
        System.out.println(result);
    }
}
