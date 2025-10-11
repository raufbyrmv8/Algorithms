package matrices;

import java.util.Scanner;

/*
Given a matrix of size n × m,
calculate the sum of elements in each row and create a one-dimensional array
where each element is equal to the sum of the elements in the corresponding row of the matrix.
*/
public class RowSumToArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int secondSize = scanner.nextInt();

        int[][] arr = new int[size][secondSize];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < secondSize; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < size; i++) {
            int sum = 0;
            for (int j = 0; j < secondSize; j++) {
                sum += arr[i][j];
            }
            System.out.print(sum + " ");
        }

    }
}
