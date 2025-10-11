package loops;

import java.util.Scanner;

// Given a natural number N, expand N! (N factorial) into its prime divisors.
public class FactorialPrimeDivisorsExpansion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        int factorial = 1;
        for (int i = 1; i <= digit; i++) {
            factorial = factorial * i;
        }

        for (int i = 2; i <= factorial; i++) {
            int counter = 0;

            while (factorial % i == 0){
                factorial = factorial / i;
                counter++;
            }

            if (counter > 0){
                System.out.println(i + "^" + counter);
            }
        }
    }
}
