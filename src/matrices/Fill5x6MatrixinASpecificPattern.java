package matrices;
/*
Fill a 5x6 matrix with the following pattern:
*/
public class Fill5x6MatrixinASpecificPattern {
    public static void main(String[] args) {
        int m = 5;
        int n = 6;

        int [][] matrix = new int[m][n];

        int counter = 1;

        for (int i = 0; i < m; i++) {
            if (i % 2 == 0){
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = counter++;
                }
            }else {
                for (int j = n - 1; j >= 0; j--) {
                    matrix[i][j] = counter++;
                }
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
