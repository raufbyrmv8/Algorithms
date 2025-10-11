package loops;

import java.util.Scanner;

// Given a natural number N, determine if it can be expressed as the sum of the squares of two distinct natural numbers.
public class SumOfSquaresRepresentation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        boolean isFound = false;

        for (int i = 1; i <= digit; i++) {
            int squares_i = i * i;
            for (int j = 1; j < i; j++) {
                int squares_j = j * j;
                int sum = squares_i + squares_j;

                if (sum == digit && i != j){
                    isFound = true;
                    break;
                }
            }
        }
        if (isFound){
            System.out.println("YES");
        }else {
            System.out.println("NO");
        }
    }
}
