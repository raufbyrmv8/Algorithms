package matrices;
/*
Fill a 5x6 array with the following pattern:
*/
public class Fill5x6ArrayInASpecificPattern {
    public static void main(String[] args) {
        int m = 5;
        int n = 6;


        int[][] matrix = new int[m][n];
        int increaseCounter = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = increaseCounter++;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
