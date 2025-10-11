package loops;

import java.util.Scanner;
// Given a natural number N, decompose it into its prime divisors.
public class PrimeDivisorsDecomposition {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();

        for (int i = 2; i <= digit; i++) {
            int counter = 0;
            while (digit % i == 0){
                digit = digit / i;
                counter++;
            }
            if (counter > 0){
                System.out.println(i + "^ " + counter);
            }
        }
    }
}
