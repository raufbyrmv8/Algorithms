package matrices;

import java.util.Scanner;

/*
Given an n x n integer array, find the number of rows that are permutations of numbers from 1 to n.
A row is considered a permutation if it contains exactly the numbers from 1 to n in any order, without repetition.
*/
public class CountRowsWithPermutations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();

        int[][] arr = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        for(int i = 0; i < m; ++i){
            for(int j = 0; j < m; ++j){
                for(int k = 0; k < m; ++k){
                    if(arr[i][j] < arr[i][k]){
                        int temp = arr[i][j];
                        arr[i][j] = arr[i][k];
                        arr[i][k] = temp;
                    }
                }
            }
        }


        int counter = 0;
        for (int i = 0; i < m; i++) {
            boolean isFound = true;
            for (int j = 0; j < m; j++) {
                if (arr[i][j] != j + 1){
                    isFound = false;
                    break;
                }
            }
            if (isFound){
                counter++;
            }else {
                counter = 0;
            }
        }
        System.out.println(counter);
    }
}
